package org.pi.projetointegradorfinal.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "vulnerabilidades")
public class Vulnerabilidade {

    // Getters e Setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigo;
    private String descricao;
    private String nivelRisco; // Ex: "Baixo", "Médio", "Alto"

    @ManyToOne
        @JoinColumn(name = "SERVIDOR_ID")
    private Servidor servidor;

}
