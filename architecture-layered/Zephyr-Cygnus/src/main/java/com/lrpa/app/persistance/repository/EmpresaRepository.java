package com.lrpa.app.persistance.repository;

import com.lrpa.app.persistance.entity.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}