package org.pi.projetointegradorfinal.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "servidores")
public class Servidor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String ip;
    private String sistemaOperacional;
    private String localizacao;

    // Um servidor pode ter vários eventos
    @OneToMany(mappedBy = "servidor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Evento> eventos = new ArrayList<>();

    // Um servidor pode ter várias vulnerabilidades
    @OneToMany(mappedBy = "servidor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vulnerabilidade> vulnerabilidades = new ArrayList<>();

    @Column(nullable = false)
    private boolean ativo = true;

    // Se você precisa rastrear quando foi a última verificação:
    private Instant ultimaVerificacao;

    // Se tiver ServerMetric entity:
    @OneToMany(mappedBy = "servidor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ServerMetric> serverMetrics = new ArrayList<>();
}
