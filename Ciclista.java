public class Ciclista {

    private int colorEquipacion;
    private int cantidadKilometros;
    private String nombreCiclista;
    private boolean pedaleando;
    private boolean tieneCasco;


    // Constructores
    public Ciclista(int color) {
        this.colorEquipacion = color;
    }

    public Ciclista(int color, int kilometros) {
        this.colorEquipacion = color;
        this.cantidadKilometros = kilometros;
    }



    // Getters y Setters
    public int getColorEquipacion() { return colorEquipacion; }
    public void setColorEquipacion(int color) { this.colorEquipacion = color; }

    public int getCantidadKilometros() { return cantidadKilometros; }
    public void setCantidadKilometros(int kilometros) { this.cantidadKilometros = kilometros; }

    public String getNombreCiclista() { return nombreCiclista; }
    public void setNombreCiclista(String nombre) { this.nombreCiclista = nombre; }

    public boolean isPedaleando() { return pedaleando; }
    public void setPedaleando(boolean pedaleando) { this.pedaleando = pedaleando; }

    public boolean isTieneCasco() { return tieneCasco; }
    public void setTieneCasco(boolean tieneCasco) { this.tieneCasco = tieneCasco; }



    // metodos
    public void entrenar() {
        System.out.println("Estás entrenando");
    }

    public void ponerseCasco() {
        System.out.println("Casco puesto en Ciclista");
    }

    public void soyCiclista() {
        System.out.println("Soy un Ciclista");
    }

    public void frenar() {
        System.out.println("Frenando en Ciclista");
    }

    public void competir() {
        System.out.println("Compitiendo en Ciclista");
    }



    // Sobrecarga de métodos
    public void entrenar(String nombreCiclista) {
        System.out.println("Soy " + nombreCiclista + " y estoy entrenando");
    }

    public void ponerseCasco(int kilometros) {
        System.out.println("Casco en Ciclista y ya lleva recorridos: " + kilometros + " km");
    }

    public void soyCiclista(int kilometros) {
        System.out.println("Soy un Ciclista con un recorrido de: " + kilometros + " km");
    }

    public void frenar(int potencia) {
        System.out.println("Frenando con una fuerza de: " + potencia);
    }

    public void competir(String colorBicicleta) {
        System.out.println("Compitiendo con una bicicleta de color: " + colorBicicleta);
    }
}