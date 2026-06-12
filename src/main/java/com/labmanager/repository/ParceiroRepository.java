package com.labmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.labmanager.model.Parceiro;

public interface ParceiroRepository extends JpaRepository<Parceiro, Long> {
}
