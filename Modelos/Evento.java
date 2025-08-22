public class Evento {
    private static int nextId = 1;
    private int id;
    private String nombreEvento;
    private String tipoEvento;
    private String fecha;
    private String horaInicio;
    private String horaFin;
    private Usuario responsable;
    private int numeroJugadores;
    private boolean pagado;
    private Cancha canchaAsignada;
    
    public Evento(String nombreEvento, String tipoEvento, String fecha,
                 String horaInicio, String horaFin, Usuario responsable,
                 int numeroJugadores, boolean pagado) {
        this.id = nextId++;
        this.nombreEvento = nombreEvento;
        this.tipoEvento = tipoEvento;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.responsable = responsable;
        this.numeroJugadores = numeroJugadores;
        this.pagado = pagado;
    }
    
    public boolean estaEnHorarioHabil() {
        // Simplificado: verifica que esté entre 8:00 y 22:00
        try {
            int hora = Integer.parseInt(horaInicio.split(":")[0]);
            return hora >= 8 && hora <= 21;
        } catch (Exception e) {
            return false;
        }
    }
    
    public int getId() { return id; }
    public String getNombreEvento() { return nombreEvento; }
    public String getTipoEvento() { return tipoEvento; }
    public String getFecha() { return fecha; }
    public String getHoraInicio() { return horaInicio; }
    public String getHoraFin() { return horaFin; }
    public Usuario getResponsable() { return responsable; }
    public int getNumeroJugadores() { return numeroJugadores; }
    public boolean isPagado() { return pagado; }
    public Cancha getCanchaAsignada() { return canchaAsignada; }
    public void setCanchaAsignada(Cancha cancha) { this.canchaAsignada = cancha; }
    
    public String toString() {
        String info = "Evento " + id + ": " + nombreEvento + " (" + tipoEvento + 
                     ") - " + fecha + " " + horaInicio + "-" + horaFin +
                     " - " + responsable.getNombre();
        if (canchaAsignada != null) {
            info += " - Cancha: " + canchaAsignada.getNumero();
        }
        return info;
    }
}