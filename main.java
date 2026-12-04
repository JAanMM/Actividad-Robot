import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Robot> arena = new ArrayList<>();
        ArrayList<Robot> chatarra = new ArrayList<>();

        System.out.print("¿Cuántos robots van a participar?: ");
        int cantidadRobots = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < cantidadRobots; i++) {
            System.out.println("Robot " + (i + 1));
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Energía: ");
            int energia = sc.nextInt();

            System.out.print("Ataque: ");
            int ataque = sc.nextInt();
            sc.nextLine();

            Robot nuevoRobot = new Robot(nombre, energia, ataque);
            arena.add(nuevoRobot);
        }

        int turno = 1;

        while (arena.size() > 1) {
            System.out.println("===== Turno " + turno + " =====");

            for (int i = 0; i < arena.size(); i++) {
                System.out.print(i + ". ");
                arena.get(i).mostrarEstado();
            }

            System.out.print("Número del robot que juega: ");
            int indiceAtacante = sc.nextInt();

            if (indiceAtacante < 0 || indiceAtacante >= arena.size()) {
                System.out.println("Número de robot inválido. Intenta de nuevo en el siguiente turno.");
                turno++;
            }

            Robot robotActual = arena.get(indiceAtacante);

            System.out.println("1. Atacar");
            System.out.println("2. Reparar");
            System.out.print("Opción: ");
            int opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.print("Número del robot a atacar: ");
                int indiceObjetivo = sc.nextInt();

                if (indiceObjetivo < 0 || indiceObjetivo >= arena.size()) {
                    System.out.println("Número de objetivo inválido. No se realizó el ataque.");
                } else if (indiceObjetivo == indiceAtacante) {
                    System.out.println("Un robot no puede atacarse a sí mismo.");
                } else {
                    Robot objetivo = arena.get(indiceObjetivo);
                    robotActual.atacar(objetivo);

                    if (!objetivo.estaActivo()) {
                        System.out.println(objetivo.nombre + " quedó fuera de combate.");
                        arena.remove(objetivo);
                        chatarra.add(objetivo);
                    }
                }
            } else if (opcion == 2) {
                robotActual.reparar();
            } else {
                System.out.println("Opción no válida.");
            }
            turno++;
        }

        System.out.println("===== Torneo finalizado =====");
        if (arena.size() == 1) {
            System.out.println("Ganador: " + arena.get(0).nombre);
        } else {
            System.out.println("No quedó ningún robot en pie.");
        }

        System.out.println("Total de turnos jugados: " + (turno - 1));

        System.out.println("Robots eliminados (chatarra) en orden de caída:");
        if (chatarra.isEmpty()) {
            System.out.println("Ninguno.");
        } else {
            for (int i = 0; i < chatarra.size(); i++) {
                System.out.println((i + 1) + ". " + chatarra.get(i).nombre);
            }
        }

        sc.close();
    }
}
