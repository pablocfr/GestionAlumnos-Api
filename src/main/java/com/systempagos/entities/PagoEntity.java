package com.systempagos.entities;

import com.systempagos.enums.PagoStatus;
import com.systempagos.enums.TypePago;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PagoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDate fecha;

    private double cantidad;

    private TypePago tipo;

    private PagoStatus status;

    private String file;

    @ManyToOne
    private EstudianteEntity estudiante;
}
