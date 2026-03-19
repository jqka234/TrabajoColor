public class Main {
    public static void main(String[] args) {

        // Crear objetos
        ArbolNavidad arbol = new ArbolNavidad(12,13);
        Ciclista ciclista = new Ciclista(3, 120);

        arbol.setNombreArbol("Navidad Feliz");
        ciclista.setNombreCiclista("Carlos");

        // Imprimir 1 atributo de cada objeto
        System.out.println("Nombre del arbol1: " + arbol.getNombreArbol());
        System.out.println("Nombre del ciclista: " + ciclista.getNombreCiclista());

    }
}