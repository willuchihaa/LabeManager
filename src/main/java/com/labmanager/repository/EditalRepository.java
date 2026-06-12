package com.labmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.labmanager.model.Edital;

public interface EditalRepository extends JpaRepository<Edital, Long> {
}
