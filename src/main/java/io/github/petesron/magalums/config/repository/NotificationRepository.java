package io.github.petesron.magalums.config.repository;

import io.github.petesron.magalums.entity.Notification;
import io.github.petesron.magalums.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByStatusInAndDateTimeBefore(List<Status> pending, LocalDateTime dateTime);
}
