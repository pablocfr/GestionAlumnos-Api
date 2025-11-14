package com.systempagos.dto;

import com.systempagos.enums.TypePago;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NewPagoDto {

    private  double cantidad;
    private TypePago typePago;
    private LocalDate date;
    private String codigoEstudiante;

}
