package com.naruto.service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "personajes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Personaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String aldea;

    @Column(nullable = false)
    private String rango;

    @Column(nullable = false)
    private String kekkeiGenkai;

    @Column(nullable = false)
    private String tecnicaEspecial;
}
