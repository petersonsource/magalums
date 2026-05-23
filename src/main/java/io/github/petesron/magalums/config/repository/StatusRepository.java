package io.github.petesron.magalums.config.repository;

import io.github.petesron.magalums.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusRepository extends JpaRepository<Status, Long> {
}
