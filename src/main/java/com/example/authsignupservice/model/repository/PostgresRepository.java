package com.example.authsignupservice.model.repository;

import com.example.authsignupservice.model.Postgres;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostgresRepository  extends JpaRepository<Postgres, Long> {}
