package com.lrpa.app.persistance.repository;

import com.lrpa.app.exception.DuplicateEntityException;
import com.lrpa.app.persistance.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByCelular(String celular);
    Optional<Cliente> findByEmailIgnoreCase(String email);

    @Query("DELETE FROM #{#entityName} c WHERE c.celular = :celular")
    @Modifying
    void deleteClienteByCelular(@Param("celular") String celular);

    @Query("SELECT c from Cliente c WHERE c.estado=true")
    List<Cliente> listCategoryActive();

    @Query("SELECT c from Cliente c WHERE c.estado=false")
    List<Cliente> listCategoryInactive();

}