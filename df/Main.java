public class Main {
    public static void main(String[] args) {
        // Instanciar los camiones
        Camion volvoFH16 = new Camion("Volvo", "FH16", "Azul", 2022, 20000, 4, true, 75500, "Diésel", false);
        Camion scaniaR500 = new Camion("Scania", "R500", "Rojo", 2020, 18000, 3, false, 120300, "Diésel", false);
        Camion hino700 = new Camion("Hino", "700 Series", "Blanco", 2021, 15000, 2, false, 45200, "Diésel", true);
        
        // Probar para el Volvo FH16
        System.out.println("Volvo FH16:");
        if (!volvoFH16.getEstado()) volvoFH16.encender();
        volvoFH16.acelerar();
        volvoFH16.frenar();
        volvoFH16.cargarMercancia();
        volvoFH16.mostrarDetalles();
        volvoFH16.imprimirMarca();
        volvoFH16.mostrarColor();
        volvoFH16.cargarCombustible("Diésel");
        volvoFH16.apagar();
        
        // Probar para el Scania R500
        System.out.println("\nScania R500:");
        if (!scaniaR500.getEstado()) scaniaR500.encender();
        scaniaR500.acelerar();
        scaniaR500.frenar();
        scaniaR500.cargarMercancia();
        scaniaR500.mostrarDetalles();
        scaniaR500.imprimirMarca();
        scaniaR500.mostrarColor();
        scaniaR500.cargarCombustible("Diésel");
        scaniaR500.apagar();
        
        // Probar para el Hino 700 Series
        System.out.println("\nHino 700 Series:");
        if (!hino700.getEstado()) hino700.encender();
        hino700.acelerar();
        hino700.frenar();
        hino700.cargarMercancia();
        hino700.mostrarDetalles();
        hino700.imprimirMarca();
        hino700.mostrarColor();
        hino700.cargarCombustible("Diésel");
        hino700.apagar();

        // Ejemplo adicional con Volvo
        if (!volvoFH16.getEstado()) {
            volvoFH16.encender();
        }
    }
}
