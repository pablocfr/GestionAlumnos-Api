package com.systempagos.repository;

import com.systempagos.entities.PagoEntity;
import com.systempagos.enums.PagoStatus;
import com.systempagos.enums.TypePago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<PagoEntity,Integer> {


    List<PagoEntity> findByEstudianteCodigo(String codigo);

    List<PagoEntity> findByStatus(PagoStatus status);

    List<PagoEntity> findByTipo(TypePago type);

}
