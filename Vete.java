import java.util.ArrayList;
import java.util.Scanner;

public class Vete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Mascota> mascotas = new ArrayList<>();
        ArrayList<Cita> citas = new ArrayList<>();
        System.out.print("Cuántas mascotas registrara?: ");
        int numMascotas = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < numMascotas; i++) {
            System.out.println("Mascota #" + (i + 1));
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Tipo de animal: ");
            String tipo = sc.nextLine();
            System.out.print("Edad: ");
            int edad = sc.nextInt();
            sc.nextLine();

            mascotas.add(new Mascota(nombre, tipo, edad));
        }
        System.out.print("Cuantas citas quiere agendar?: ");
        int numCitas = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < numCitas; i++) {
            System.out.println("cita #" + (i + 1));
            System.out.print("Fecha (dd-mm-aaaa): ");
            String fecha = sc.nextLine();
            System.out.print("Hora: (H:M y Jornada): ");
            String hora = sc.nextLine();
            System.out.print("Motivo: ");
            String motivo = sc.nextLine();
            System.out.println("Seleccione la mascota para la cita:");
            for (int j = 0; j < mascotas.size(); j++) {
                System.out.println((j + 1) + ". " + mascotas.get(j).nombre + " (" + mascotas.get(j).tipoAnimal + ")");
            }
            int seleccion = sc.nextInt();
            sc.nextLine();
            Mascota mascotaSeleccionada = mascotas.get(seleccion - 1);
            citas.add(new Cita(fecha, hora, motivo, mascotaSeleccionada));
        }

        System.out.println("Lista de citas:");
        for (Cita cita : citas) {
            cita.mostrarCita();
        }
        sc.close();
    }
}
