public class Cancha {
    private int numero;
    private String tipo;
    private int capacidad;
    private double costoHora;
    private boolean ocupada;
    
    public Cancha(int numero, String tipo, int capacidad, double costoHora) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.costoHora = costoHora;
        this.ocupada = false;
    }
    
    public int getNumero() { return numero; }
    public String getTipo() { return tipo; }
    public int getCapacidad() { return capacidad; }
    public double getCostoHora() { return costoHora; }
    public boolean isOcupada() { return ocupada; }
    public void setOcupada(boolean ocupada) { this.ocupada = ocupada; }
    
    public String toString() {
        return "Cancha " + numero + " - " + tipo + " (Cap: " + capacidad + 
               ", Costo: $" + costoHora + "/h) " + (ocupada ? "[OCUPADA]" : "[DISPONIBLE]");
    }
}