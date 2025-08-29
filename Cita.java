public class Cita {
    public String fecha;
    public String hora;
    public String motivo;
    public Mascota mascota;

    public Cita(String fecha, String hora, String motivo, Mascota mascota) {
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.mascota = mascota;
    }

    public void mostrarCita() {
        System.out.println("Usted saco una cita para " + mascota.nombre + " (" + mascota.tipoAnimal + ") el " + fecha + " a las " + hora + " por el siguiente motivo el cual es: " + motivo + ".");
    }
}