package com.systempagos.controller;

import com.systempagos.entities.EstudianteEntity;
import com.systempagos.entities.PagoEntity;
import com.systempagos.enums.PagoStatus;
import com.systempagos.enums.TypePago;
import com.systempagos.repository.EstudianteRepository;
import com.systempagos.repository.PagoRepository;
import com.systempagos.service.impl.PagoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@RestController
@CrossOrigin("*")
public class PagoController {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired
    private PagoServiceImpl pagoServiceImpl;

    @GetMapping("/estudiantes")
    public List<EstudianteEntity> listarEstudiantes(){
        return estudianteRepository.findAll();
    }

    @GetMapping("/estudiantes/{codigo}")
    public EstudianteEntity listarEstudiantePorCodigo(@PathVariable String codigo){
        return estudianteRepository.findByCodigo(codigo);
    }

    @GetMapping("/estudiantesPorPrograma")
    public List<EstudianteEntity> listarEstudiantePorPrograma(@RequestParam String programaId){
        return estudianteRepository.findByProgramaId(programaId);
    }

    @GetMapping("/pagos")
    public List<PagoEntity> listarPagos(){
        return pagoRepository.findAll();
    }

    @GetMapping("/pagos/{id}")
    public PagoEntity listarPagoPorId(@PathVariable Integer id){
        return pagoRepository.findById(id).get();
    }

    @GetMapping("/estudiantes/{codigo}/pagos")
    public List<PagoEntity> listarPagosPorCodigoEstudiante(@PathVariable String codigo){
        return pagoRepository.findByEstudianteCodigo(codigo);
    }

    @GetMapping("/pagosPorStatus")
    public List<PagoEntity> listarPagosPorStatus(@RequestParam PagoStatus status){
        return pagoRepository.findByStatus(status);
    }

    @GetMapping("/pagos/porTipo")
    public List<PagoEntity> listarPagoPorType(@RequestParam TypePago type){
        return pagoRepository.findByTipo(type);
    }

    @PutMapping("/pagos/{pagoId}/actualizarPago")
    public PagoEntity actualizarStatusDePago(@RequestParam PagoStatus status, @PathVariable Integer pagoId){
        return pagoServiceImpl.actualizarPagoPorStatus(status, pagoId);
    }

    @PostMapping(path = "/pagos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public PagoEntity guardarPago(@RequestParam("file") MultipartFile file, double cantidad, TypePago type, LocalDate date, String codigoEstudiante) throws IOException {
        return pagoServiceImpl.savePago(file, cantidad, type, date, codigoEstudiante);
    }

    @GetMapping(value = "/pagoFile/{id}", produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] listarArchivoPorId(@PathVariable Integer id) throws IOException {
        return pagoServiceImpl.getArchivoPorId(id);
    }
}
