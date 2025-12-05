package aplicacion;

import java.time.LocalDateTime;
import java.util.Scanner;

import packages.Agenda;
import packages.Ticket;

public class Main {

    public static void main(String[] args) {

        Agenda agenda = new Agenda();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("----- MENU ORA -----");
            System.out.println("1. Registrar ticket");
            System.out.println("2. Consultar tickets vencidos por zona");
            System.out.println("3. Consultar tickets activos por zona");
            System.out.println("4. Mostrar agenda completa");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            while (!sc.hasNextInt()) {
                System.out.print("Introduce un numero: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar salto de línea

            switch (opcion) {
                case 1 -> {
                    System.out.print("Matricula: ");
                    String matricula = sc.nextLine();

                    System.out.print("Zona: ");
                    int zona = sc.nextInt();

                    System.out.print("Duracion (minutos): ");
                    int duracion = sc.nextInt();
                    sc.nextLine();

                    LocalDateTime inicio = LocalDateTime.now();
                    Ticket t = new Ticket(matricula, zona, inicio, duracion);
                    agenda.add(t);
                    System.out.println("Ticket registrado: " + t);
                }

                case 2 -> {
                    System.out.print("Zona: ");
                    int zonaV = sc.nextInt();
                    sc.nextLine();

                    Agenda vencidos = agenda.filtrarVencidos(zonaV);
                    System.out.println("Tickets vencidos en zona " + zonaV + ":");
                    System.out.println(vencidos);
                }

                case 3 -> {
                    System.out.print("Zona: ");
                    int zonaA = sc.nextInt();
                    sc.nextLine();

                    Agenda activos = agenda.filtrarActivos(zonaA);
                    System.out.println("Tickets activos en zona " + zonaA + ":");
                    System.out.println(activos);
                }

                case 4 -> {
                    System.out.println("Agenda completa:");
                    System.out.println(agenda);
                }

                case 0 -> System.out.println("Saliendo...");

                default -> System.out.println("Opcion no valida");
            }
        } while (opcion != 0);

        sc.close();
    }
}
