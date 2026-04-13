package com.example.departamentos;

public class Departamento {

    private String nombre;
    private String capital;
    private long poblacion;

    public Departamento(String nombre, String capital, long poblacion) {
        this.nombre   = nombre;
        this.capital  = capital;
        this.poblacion = poblacion;
    }

    public String getNombre()    { return nombre; }
    public String getCapital()   { return capital; }
    public long   getPoblacion() { return poblacion; }

    /** Formatea la población con puntos como separador de miles */
    public String getPoblacionFormateada() {
        return String.format("%,d", poblacion).replace(',', '.');
    }
}