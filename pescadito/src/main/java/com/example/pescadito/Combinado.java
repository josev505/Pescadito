package com.example.pescadito;

import jakarta.persistence.*;

@Entity
@Table(name = "combinado")
public class Combinado{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private boolean id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String descripcion;

    @Column(nullable = false)
    private Double precio;

    @Column(nullable = false)
    private Boolean disponible;

    @Column(nullable = false)
    private static String categoria;


    //Constructor
    public Combinado(){

    }

    public Combinado (boolean id, String nombre, String descripcion, Double precio, Boolean disponibilidad, String categoria){
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.disponible = disponibilidad;
        this.categoria = categoria;
    }

    //Getter and Setter
    public boolean getId() {
        return id;
    }

    public void setId(boolean id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public static String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}


