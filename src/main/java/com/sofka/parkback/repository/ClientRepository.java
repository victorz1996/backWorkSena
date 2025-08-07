package com.sofka.parkback.repository;

import com.sofka.parkback.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    Client findClientByNumberId(String numberId);
}
