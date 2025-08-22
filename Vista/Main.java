public class Main {
    private Controlador controlador;
    
    public static void main(String[] args) {
        Main sistema = new Main();
        sistema.iniciar();
    }
    
    public void iniciar() {
        controlador = new Controlador();
        
        // Agregar canchas iniciales
        controlador.agregarCancha(1, "Fútbol", 22, 50.0);
        controlador.agregarCancha(2, "Fútbol", 16, 40.0);
        controlador.agregarCancha(3, "Baloncesto", 10, 30.0);
        controlador.agregarCancha(4, "Tenis", 4, 25.0);
        
        // Menú principal
        mostrarMenu();
    }
    
    public void mostrarMenu() {
        System.out.println("=== SISTEMA DE CANCHAS DEPORTIVAS ===");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Registrar evento");
        System.out.println("3. Mostrar canchas");
        System.out.println("4. Mostrar eventos confirmados");
        System.out.println("5. Mostrar lista de espera");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
        
        // Aquí iría la lógica para leer la opción del usuario
        // Por simplicidad, vamos a simular algunas operaciones
        simularOperaciones();
    }
    
    public void simularOperaciones() {
        System.out.println("\n--- Simulando operaciones ---");
        
        // Registrar usuario
        boolean usuarioCreado = controlador.registrarUsuario("Juan Pérez");
        if (usuarioCreado) {
            System.out.println("Usuario registrado exitosamente");
        }
        
        // Registrar evento
        int resultadoEvento = controlador.registrarEvento("Torneo Fútbol", "campeonato", 
            "2024-03-15", "10:00", "12:00", "Juan Pérez", 20, true);
        
        if (resultadoEvento > 0) {
            System.out.println("Evento registrado en cancha: " + resultadoEvento);
        } else if (resultadoEvento == -1) {
            System.out.println("Evento añadido a lista de espera");
        } else {
            System.out.println("Error al registrar evento");
        }
        // Mostrar canchas
        System.out.println("\n--- Canchas disponibles ---");
        ArrayList<Cancha> canchas = controlador.getCanchas();
        for (Cancha cancha : canchas) {
            System.out.println(cancha);
        }
        
        // Mostrar eventos confirmados
        System.out.println("\n--- Eventos confirmados ---");
        ArrayList<Evento> eventos = controlador.getEventosConfirmados();
        for (Evento evento : eventos) {
            System.out.println(evento);
        }
        // Mostrar empleados
        System.out.println("\n--- Empleados ---");
        ArrayList<Empleado> empleados = controlador.getEmpleados();
        for (Empleado empleado : empleados) {
            System.out.println(empleado);
        }
        
        // Simular asignación manual por empleado
        System.out.println("\n--- Asignación manual por empleado ---");
        boolean asignado = controlador.asignarCanchaManual(1, 3, "Carlos López");
        if (asignado) {
            System.out.println("Cancha asignada manualmente por empleado");
        }
    }
}