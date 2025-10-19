package edu.umg.veterinaria;

import java.time.LocalDateTime;

public class cita {
    private long id;
    private dueno dueno;
    private paciente paciente;
    private LocalDateTime fechaHora;
    private estadoCita estado;
    private String motivoCancelacion;

    public cita(long id, dueno dueno, paciente paciente, LocalDateTime fechaHora) {
        this.id = id;
        this.dueno = dueno;
        this.paciente = paciente;
        this.fechaHora = fechaHora;
        this.estado = estadoCita.PROGRAMADA;
    }

    public void reagendar(LocalDateTime nuevaFecha) {
        if (estado == estadoCita.PROGRAMADA || estado == estadoCita.REAGENDADA) {
            this.fechaHora = nuevaFecha;
            this.estado = estadoCita.REAGENDADA;
        } else {
            System.out.println("No se puede reagendar una cita cancelada o atendida.");
        }
    }

    public void cancelar(String motivo) {
        if (estado != estadoCita.ATENDIDA) {
            this.estado = estadoCita.CANCELADA;
            this.motivoCancelacion = motivo;
        }
    }

    public void marcarAtendida() {
        if (estado != estadoCita.CANCELADA) {
            this.estado = estadoCita.ATENDIDA;
        }
    }

    public String resumen() {
        return "Cita #" + id + " - " + paciente.getNombre() + " (" + estado + ") - " + fechaHora +
                (estado == estadoCita.CANCELADA ? " Motivo: " + motivoCancelacion : "");
    }
}

