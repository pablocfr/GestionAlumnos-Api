package com.systempagos.repository;

import com.systempagos.entities.EstudianteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstudianteRepository extends JpaRepository<EstudianteEntity, String> {

    EstudianteEntity findByCodigo(String codigo);

    List<EstudianteEntity> findByProgramaId(String id);

}
