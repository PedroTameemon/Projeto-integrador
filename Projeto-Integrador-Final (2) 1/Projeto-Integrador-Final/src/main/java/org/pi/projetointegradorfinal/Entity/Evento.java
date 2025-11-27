package org.pi.projetointegradorfinal.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Table(name = "eventos")
public class Evento {

    // Getters e Setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;
    private String descricao;
    private LocalDateTime dataHora;

    @ManyToOne
    @JoinColumn(name = "servidor_id")
    private Servidor servidor;

}
