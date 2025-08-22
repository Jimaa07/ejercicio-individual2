import java.util.ArrayList;
public class Controlador {
    private Complejo complejo;
    
    public Controlador() {
        this.complejo = new Complejo();
    }
    
    public boolean agregarCancha(int numero, String tipo, int capacidad, double costo) {
        Cancha cancha = new Cancha(numero, tipo, capacidad, costo);
        return complejo.agregarCancha(cancha);
    }
    
    public boolean registrarUsuario(String nombre) {
        Usuario usuario = new Usuario(nombre);
        return complejo.agregarUsuario(usuario);
    }
    
    public int registrarEvento(String nombreEvento, String tipoEvento, String fecha,
                             String horaInicio, String horaFin, String responsable,
                             int jugadores, boolean pagado) {
        Usuario usuario = complejo.buscarUsuario(responsable);
        if (usuario != null) {
            Evento evento = new Evento(nombreEvento, tipoEvento, fecha, horaInicio,
                                     horaFin, usuario, jugadores, pagado);
            return complejo.agregarEvento(evento);
        }
        return -2; // Usuario no encontrado
    }
    
    public ArrayList<Cancha> getCanchas() {
        return complejo.getCanchas();
    }
    
    public ArrayList<Evento> getEventosConfirmados() {
        return complejo.getEventosConfirmados();
    }
    
    public ArrayList<Evento> getListaEspera() {
        return complejo.getListaEspera();
    }
}