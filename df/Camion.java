public class Camion {
    // Atributos
    private String marca;
    private String modelo;
    private String color;
    private int añoFabricacion;
    private int capacidadCarga;
    private int numeroEjes;
    private boolean traccion4x4;
    private int kilometraje;
    private String combustible;
    private boolean estado; // true = Encendido, false = Apagado
    
       // Métodos getter y setter para estado
    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    // Constructor
    public Camion(String marca, String modelo, String color, int añoFabricacion, int capacidadCarga, 
                  int numeroEjes, boolean traccion4x4, int kilometraje, String combustible, boolean estado) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.añoFabricacion = añoFabricacion;
        this.capacidadCarga = capacidadCarga;
        this.numeroEjes = numeroEjes;
        this.traccion4x4 = traccion4x4;
        this.kilometraje = kilometraje;
        this.combustible = combustible;
        this.estado = estado;
    }
    
    // Métodos
    public void encender() {
        if (!estado) {
            estado = true;
            System.out.println("Camión " + modelo + " encendido.");
        }
    }
    
    public void apagar() {
        if (estado) {
            estado = false;
            System.out.println("Camión " + modelo + " apagado.");
        }
    }

    public void acelerar() {
        System.out.println("El camión " + modelo + " está acelerando.");
    }

    public void frenar() {
        System.out.println("El camión " + modelo + " está frenando.");
    }

    public void cargarMercancia() {
        System.out.println("Cargando mercancía en el camión " + modelo + ".");
    }

    public void mostrarDetalles() {
        System.out.println("Detalles del Camión: ");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Color: " + color);
        System.out.println("Año de fabricación: " + añoFabricacion);
        System.out.println("Capacidad de carga: " + capacidadCarga + " kg");
        System.out.println("Número de ejes: " + numeroEjes);
        System.out.println("Tracción 4x4: " + (traccion4x4 ? "Sí" : "No"));
        System.out.println("Kilometraje: " + kilometraje + " km");
        System.out.println("Combustible: " + combustible);
        System.out.println("Estado: " + (estado ? "Encendido" : "Apagado"));
    }

    public void imprimirMarca() {
        System.out.println("Marca: " + marca);
    }

    public void mostrarColor() {
        System.out.println("Color: " + color);
    }

    public void cargarCombustible(String tipoCombustible) {
        System.out.println("El camión " + modelo + " ha sido tanqueado con " + tipoCombustible + ".");
    }


}
