package com.tuempresa.bicicletas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("bicicletas") // Nombre de la tabla en la base de datos
public class Bicicleta {

    @Id
    private Long id;
    private String marca;
    private String modelo;
    private String color;
    private Boolean disponible;

    public Bicicleta() {
    }

    public Bicicleta(Long id, String marca, String modelo, String color, Boolean disponible) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.disponible = disponible;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }
}


