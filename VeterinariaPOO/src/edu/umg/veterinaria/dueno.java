package edu.umg.veterinaria;

public class dueno{
    private long id;
    private String nombreCompleto;
    private String telefono;
    private String correo;
    private String direccion;

    // Constructor completo
    public dueno(long id, String nombreCompleto, String telefono, String correo, String direccion) {
        this.id = id;
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        this.correo = correo;
        this.direccion = direccion;
    }

    // Constructor con valores por defecto
    public dueno(long id, String nombreCompleto, String telefono) {
        this(id, nombreCompleto, telefono, null, "Sin dirección");
    }

    // Getters y setters con validación
    public long getId() {
        return id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.isBlank()) {
            throw new IllegalArgumentException("El espacio nombre no puede estar vacío");
        }
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("Numero de teléfono no válido");
        }
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public String resumen() {
        return "Dueño #" + id + " - " + nombreCompleto + " (" + telefono + ")";
    }
}
