public class Empleado extends Usuario {
    
    public Empleado(String nombre) {
        super(nombre);
    }
    
    public boolean asignarCancha(Evento evento, Cancha cancha) {
        // Verificar que la cancha sea del tipo correcto
        if (!cancha.getTipo().equals(evento.getTipoEvento())) {
            return false;
        }
        
        // Verificar que la cancha tenga capacidad suficiente
        if (cancha.getCapacidad() < evento.getNumeroJugadores()) {
            return false;
        }
        
        // Verificar que la cancha no esté ocupada
        if (cancha.isOcupada()) {
            return false;
        }
        
        // Asignar la cancha al evento
        cancha.setOcupada(true);
        evento.setCanchaAsignada(cancha);
        return true;
        }
    
    public boolean cancelarEvento(Evento evento) {
        if (evento.getCanchaAsignada() != null) {
            evento.getCanchaAsignada().setOcupada(false);
            evento.setCanchaAsignada(null);
            return true;
        }
        return false;
    }
    
    public String toString() {
        return "Empleado: " + getNombre();
    }
}
