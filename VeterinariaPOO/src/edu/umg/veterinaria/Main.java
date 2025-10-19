package edu.umg.veterinaria;

import java.time.LocalDateTime;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        dueno[] duenos = new dueno[500];
        paciente[] pacientes = new paciente[1000];
        cita[] citas = new cita[40];
        Random random = new Random();

        // Generar dueños
        for (int i = 0; i < duenos.length; i++) {
            long id = i + 1;
            String telefono = "502-" + (10000000 + random.nextInt(90000000));
            duenos[i] = new dueno(id, "Dueño " + id, telefono);
        }

        // Generar mascotas
        for (int i = 0; i < pacientes.length; i++) {
            long id = i + 1;
            String especie = (i % 2 == 0) ? "perro" : "gato";
            int edadMeses = (i % 120) + 1;
            double peso = 1.0 + (i % 30);
            long duenoId = (i / 2);
            pacientes[i] = new paciente(id, "Mascota " + id, especie, "mestizo", edadMeses, peso);
        }

        // Imprimir verificación
        System.out.println("\n--- Primeros 3 Dueños ---");
        for (int i = 0; i < 3; i++) {
            System.out.println(duenos[i].resumen());
        }

        System.out.println("\n--- Primeras 6 Mascotas ---");
        for (int i = 0; i < 6; i++) {
            System.out.println(pacientes[i].resumen());
        }

        // Reportes
        int cachorros = 0, perros = 0, gatos = 0;
        double pesoPerros = 0, pesoGatos = 0;

        for (paciente p : pacientes) {
            if (p.esCachorro()) cachorros++;
            if (p.getEspecie().equals("perro")) {
                perros++;
                pesoPerros += p.getPesoKg();
            } else {
                gatos++;
                pesoGatos += p.getPesoKg();
            }
        }

        System.out.println("\nCachorros: " + cachorros);
        System.out.println("Perros: " + perros + ", Gatos: " + gatos);
        System.out.println("Peso promedio perro: " + (pesoPerros / perros));
        System.out.println("Peso promedio gato: " + (pesoGatos / gatos));

        // Top 5 longevos (manual)
        paciente[] top5 = new paciente[5];
        for (paciente p : pacientes) {
            for (int j = 0; j < top5.length; j++) {
                if (top5[j] == null || p.getEdadMeses() > top5[j].getEdadMeses()) {
                    // mover hacia abajo
                    for (int k = top5.length - 1; k > j; k--) {
                        top5[k] = top5[k - 1];
                    }
                    top5[j] = p;
                    break;
                }
            }
        }

        System.out.println("\n--- Top 5 Mascotas más longevas ---");
        for (paciente p : top5) {
            System.out.println(p.resumen());
        }

        // Citas
        for (int i = 0; i < 40; i++) {
            dueno d = duenos[i];
            paciente p = pacientes[i * 2]; // 1 mascota por dueño
            LocalDateTime fecha = LocalDateTime.now().plusDays(1).withHour(10).plusHours(i % 2);
            citas[i] = new cita(i + 1, d, p, fecha);

            if ((i + 1) % 2 == 0) {
                citas[i].reagendar(fecha.plusDays(1));
            } else if ((i + 1) % 3 == 0) {
                citas[i].cancelar("No puede asistir");
            } else {
                citas[i].marcarAtendida();
            }
        }

        System.out.println("\n--- Resumen Citas ---");
        for (int i = 0; i < Math.min(citas.length, 40); i++) {
            if (citas[i] != null) System.out.println(citas[i].resumen());
        }
    }
}
