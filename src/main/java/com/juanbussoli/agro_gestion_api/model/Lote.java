package com.juanbussoli.agro_gestion_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Lote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre; // Ej: "La Candelaria - Lote 5"
    private Double superficieHas; // Ej: 150.5 (hectáreas)
    private String cultivoActual; // Ej: "Soja", "Maíz", "Trigo"

    @Enumerated(EnumType.STRING) // Le decimos a JPA que guarde el nombre del Enum, no el número
    private EstadoLote estado;
}
