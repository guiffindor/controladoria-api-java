package com.controladoria.api.infra.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.controladoria.api.domain.entity.SchedulerLock;

@Repository
public interface SchedulerLockRepository extends JpaRepository<SchedulerLock, UUID> {
    Optional<SchedulerLock> findByLockName(String lockName);
}