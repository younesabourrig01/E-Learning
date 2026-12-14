package com.example.announcement.service;

import com.example.announcement.client.UserFeignClient;
import com.example.announcement.dto.AnnRequestDTO;
import com.example.announcement.dto.AnnResponseDTO;
import com.example.announcement.exception.BadRequestException;
import com.example.announcement.exception.ResourceNotFoundException;
import com.example.announcement.messaging.AnnProducer;
import com.example.announcement.model.Announcement;
import com.example.announcement.model.User;
import com.example.announcement.repository.AnnRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnnService {

    private final AnnRepository annRepository;
    private final UserFeignClient userFeignClient;
    private final AnnProducer annProducer;

    public AnnService(
            AnnRepository annRepository,
            UserFeignClient userFeignClient,
            AnnProducer annProducer
    ) {
        this.annRepository = annRepository;
        this.userFeignClient = userFeignClient;
        this.annProducer = annProducer;
    }

    public AnnResponseDTO createAnnouncement(AnnRequestDTO request) {
        // 1. Fetch user via OpenFeign (Optional) -> 404 if not found
        User user = userFeignClient.getUserById(request.getAdminId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Utilisateur introuvable avec l'id : " + request.getAdminId()
                ));

        // 2. Check ADMIN role -> 400 if not ADMIN
        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
            throw new BadRequestException("Seul un utilisateur avec le rôle ADMIN peut publier une annonce");
        }

        // 3. Map DTO to Entity and save in DB
        Announcement announcement = new Announcement();
        announcement.setTitle(request.getTitle());
        announcement.setMessage(request.getMessage());
        announcement.setAdminId(request.getAdminId());
        announcement.setCreatedAt(LocalDateTime.now());

        Announcement saved = annRepository.save(announcement);

        // 4. Map Entity to Response DTO
        AnnResponseDTO response = new AnnResponseDTO(
                saved.getId(),
                saved.getTitle(),
                saved.getMessage(),
                saved.getAdminId(),
                saved.getCreatedAt()
        );

        // 5. Publish async event to RabbitMQ
        annProducer.sendAnnouncementCreated(response);

        return response;
    }

    public List<AnnResponseDTO> getAllAnnouncements() {
        return annRepository.findAll()
                .stream()
                .map(ann -> new AnnResponseDTO(
                        ann.getId(),
                        ann.getTitle(),
                        ann.getMessage(),
                        ann.getAdminId(),
                        ann.getCreatedAt()
                ))
                .toList();
    }

    public String deleteAnnouncement(Long id) {
        // 1. Check existence or throw 404
        Announcement existing = annRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Annonce introuvable avec l'id : " + id));

        // 2. Delete from DB
        annRepository.delete(existing);

        // 3. Publish async delete event to RabbitMQ
        annProducer.sendAnnouncementDeleted(id);

        return "Announcement '" +id+ "' deleted";
    }
}
