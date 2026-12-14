package com.example.announcement.repository;

import com.example.announcement.model.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnRepository extends JpaRepository<Announcement, Long> {
}