package edu.umg.veterinaria;

public class paciente {
    private long id;
    private String nombre;
    private String especie;
    private String raza;
    private int edadMeses;
    private double pesoKg;

    // Constructor completo
    public paciente(long id, String nombre, String especie, String raza, int edadMeses, double pesoKg) {
        this.id = id;
        setNombre(nombre);
        setEspecie(especie);
        this.raza = raza;
        this.edadMeses = edadMeses;
        this.pesoKg = pesoKg;
    }

    // Constructor corto con valores por defecto
    public paciente(long id, String nombre, String especie) {
        this(id, nombre, especie, "mestizo", 1, 1.0);
    }

    public long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre inválido");
        }
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        if (especie == null || especie.isBlank()) {
            throw new IllegalArgumentException("Especie inválida");
        }
        this.especie = especie;
    }

    public int getEdadMeses() {
        return edadMeses;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public boolean esCachorro() {
        return edadMeses < 12;
    }

    public String resumen() {
        return "Mascota #" + id + " - " + nombre + " (" + especie + "), edad: " + edadMeses + " meses, peso: " + pesoKg + " kg";
    }
}
