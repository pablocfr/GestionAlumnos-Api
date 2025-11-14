package com.systempagos;

import com.systempagos.entities.EstudianteEntity;
import com.systempagos.entities.PagoEntity;
import com.systempagos.enums.PagoStatus;
import com.systempagos.enums.TypePago;
import com.systempagos.repository.EstudianteRepository;
import com.systempagos.repository.PagoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.Random;
import java.util.UUID;

@SpringBootApplication
public class SystemPagosApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SystemPagosApiApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(EstudianteRepository estudianteRepository, PagoRepository pagoRepository) {
        return args -> {
          estudianteRepository.save(EstudianteEntity.builder()
                  .id(UUID.randomUUID().toString())
                  .nombre("Christian")
                  .apellido("Flores")
                  .programaId("LTA1")
                  .codigo("1234")
                  .build()
          );

            estudianteRepository.save(EstudianteEntity.builder()
                    .id(UUID.randomUUID().toString())
                    .nombre("Diego")
                    .apellido("Reyes")
                    .programaId("LTA12")
                    .codigo("42332")
                    .build()
            );

            estudianteRepository.save(EstudianteEntity.builder()
                    .id(UUID.randomUUID().toString())
                    .nombre("Gianfranco")
                    .apellido("Marino")
                    .programaId("LTA1")
                    .codigo("123434")
                    .build()
            );

            TypePago tiposPago[] = TypePago.values();
            Random random = new Random();

            estudianteRepository.findAll().forEach(estudiante -> {
                for (int i = 0; i < 10; i++) {
                    int index = random.nextInt(tiposPago.length);
                    PagoEntity pago = PagoEntity.builder()
                            .cantidad(1000+(int)(Math.random()*20000))
                            .tipo(tiposPago[index])
                            .status(PagoStatus.CREADO)
                            .fecha(LocalDate.now())
                            .estudiante(estudiante)
                            .build();
                    pagoRepository.save(pago);
                }
            });
        };
    }
}
