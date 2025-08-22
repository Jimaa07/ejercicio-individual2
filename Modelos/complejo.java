public class Complejo {
    private ArrayList<Cancha> canchas;
    private ArrayList<Evento> eventosConfirmados;
    private ArrayList<Evento> listaEspera;
    private ArrayList<Usuario> usuarios;
    
    public Complejo() {
        this.canchas = new ArrayList<>();
        this.eventosConfirmados = new ArrayList<>();
        this.listaEspera = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }
    
    public boolean agregarCancha(Cancha cancha) {
        return canchas.add(cancha);
    }
    
    public boolean agregarUsuario(Usuario usuario) {
        return usuarios.add(usuario);
    }
    
    public Usuario buscarUsuario(String nombre) {
        for (Usuario usuario : usuarios) {
            if (usuario.getNombre().equals(nombre)) {
                return usuario;
            }
        }
        return null;
    }
    
    public int agregarEvento(Evento evento) {
        // Regla 1: Solo eventos entre 8:00 y 22:00
        if (!evento.estaEnHorarioHabil()) {
            return -3; // Fuera de horario
        }
        
        // Regla 2: Para campeonatos debe estar pagado
        if (evento.getTipoEvento().equals("campeonato") && !evento.isPagado()) {
            return -4; // Pago requerido
        }
        
        // Regla 3: No eventos los lunes (simplificado)
        if (evento.getFecha().contains("lunes")) {
            return -5; // Lunes no disponible
        }
        
        // Buscar cancha disponible
        for (Cancha cancha : canchas) {
            if (cancha.getTipo().equals(evento.getTipoEvento()) && 
                cancha.getCapacidad() >= evento.getNumeroJugadores() &&
                !cancha.isOcupada()) {
                
                cancha.setOcupada(true);
                evento.setCanchaAsignada(cancha);
                eventosConfirmados.add(evento);
                return cancha.getNumero(); // Cancha asignada
            }
        }
         // Si no hay cancha disponible, ir a lista de espera
        listaEspera.add(evento);
        return -1; // Lista de espera
    }
    
    public ArrayList<Cancha> getCanchas() {
        return new ArrayList<>(canchas);
    }
    
    public ArrayList<Evento> getEventosConfirmados() {
        return new ArrayList<>(eventosConfirmados);
    }
    
    public ArrayList<Evento> getListaEspera() {
        return new ArrayList<>(listaEspera);
    }
}
