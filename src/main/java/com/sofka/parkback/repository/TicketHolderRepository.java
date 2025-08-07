package com.sofka.parkback.repository;

import com.sofka.parkback.entity.TicketHolder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketHolderRepository extends JpaRepository<TicketHolder, Long> {
}
