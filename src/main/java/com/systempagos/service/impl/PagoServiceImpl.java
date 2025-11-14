package com.systempagos.service.impl;

import com.systempagos.entities.EstudianteEntity;
import com.systempagos.entities.PagoEntity;
import com.systempagos.enums.PagoStatus;
import com.systempagos.enums.TypePago;
import com.systempagos.repository.EstudianteRepository;
import com.systempagos.repository.PagoRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.UUID;

@Service
@AllArgsConstructor
@Transactional
public class PagoServiceImpl {

    private PagoRepository pagoRepository;
    private EstudianteRepository estudianteRepository;

    public PagoEntity savePago(MultipartFile file, double cantidad, TypePago tipoPago, LocalDate date, String codigoEstudiante) throws IOException {
        /*
            - Creamos una ruta donde guardara el archivo
            - Syste.getProperty: Obtiene la ruta del directorio personal del usuario del S.O.
        */
        Path folderPath = Paths.get(System.getProperty("user.home"), "enset-data", "pagos");
        Files.createDirectories(folderPath);

        String fileName = UUID.randomUUID().toString();

        //Creamos un path para el archivo PDF que se guardara en enset/data
        Path filePath = Paths.get(System.getProperty("user.home"), "enset-data", "pagos", fileName + " .pdf");

        //Files.getInputStream(): Obtiene el flujo de datos del archivo recibido desde la solicitud HTTP
        //fILES.copy(...): Copia los datos del archivo al destino filePath
        Files.copy(file.getInputStream(), filePath);

        EstudianteEntity estudiante = estudianteRepository.findByCodigo(codigoEstudiante);

        PagoEntity pago = PagoEntity.builder()
                .tipo(tipoPago)
                .status(PagoStatus.CREADO)
                .fecha(date)
                .estudiante(estudiante)
                .cantidad(cantidad)
                .file(filePath.toUri().toString())
                .build();

        return pagoRepository.save(pago);

        /*
            - Estudiante estudiante = new Estudiante();
            - estudiante.setId(dto.getIdEstudiante());
            - De la menera que esta arriba creamos un objeto estudiante y seteamos el ID del DTO. Asi pasamos el obj. completo.
        */
    }

    public byte[] getArchivoPorId(Integer pagoId) throws IOException {
        PagoEntity pago = pagoRepository.findById(pagoId).get();
        /*
            - pago.getFile(): Obtiene la URI del archivo guardado
            - URI.create(...): Convierte la cadena en un objeto URI
            - Path.of(...): Convierte el URI en un Path
            - Files.readAllaBytes(): Lee el contenido del archivo y lo devuelve en un array de bytes
        */
        return Files.readAllBytes(Path.of(URI.create(pago.getFile())));
    }

    public PagoEntity actualizarPagoPorStatus(PagoStatus status, Integer id){
        PagoEntity pago = pagoRepository.findById(id).get();
        pago.setStatus(status);
        return pagoRepository.save(pago);
    }

}
