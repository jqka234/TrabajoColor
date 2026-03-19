public class ArbolNavidad {

    private int Color;
    private int CantidadEsferas;
    private String NombreArbol;
    private boolean Encendido;
    private boolean TieneEsferas ;

    //constructor
    public ArbolNavidad(int color) {
        this.Color = color;
    }
    //constructor
    public ArbolNavidad(int Color,int CantidadEsferas){
        this.Color=Color;
        this.CantidadEsferas=CantidadEsferas;
    }

    //get / set

    public int  getColor() {
        return Color;
    }
    public int getCantidadEsferas() {
        return CantidadEsferas;
    }
    public String getNombreArbol() {
        return NombreArbol;
    }
    public boolean Encendido() {
        return Encendido;
    }
    public boolean TieneEsferas() {
        return TieneEsferas;
    }


    public void setColor(int Color) {
        this.Color = Color;
    }
    public void setCantidadEsferas(int CantidadEsferas) {
        this.CantidadEsferas = CantidadEsferas;
    }
    public void setNombreArbol(String NombreArbol) {
        this.NombreArbol = NombreArbol;
    }
    public void setEncendido(boolean Encendido) {
        this.Encendido = Encendido;
    }
    public void setTieneEsferas(boolean TieneEsferas) {
        this.TieneEsferas = TieneEsferas;
    }



    //metodos

    public void Arboleear(){
        System.out.println("Estas Arboleando");
    }

    public void ponerEstrella(){
        System.out.println("Estrella en ArbolNavidad");
    }

    public void UnArbol(){
        System.out.println("Soy un Arbol");
    }

    public void TalarArbol(){
        System.out.println("Talara en ArbolNavidad");
    }

    public void DibujarArbol(){
        System.out.println("Dibujara en ArbolNavidad");
    }


    //sobrecarga
    public void Arboleear(String NombreArbol){
        System.out.println("Soy "+ NombreArbol+ " Estas Arboleando");
    }

    public void ponerEstrella(int CantidadEsferas){
        System.out.println("Estrella en ArbolNavidad y tiene esferas: "+CantidadEsferas);
    }

    public void UnArbol(int CantidadEsferas){
        System.out.println("Soy un Arbol con un Cantidad de Esferas: "+CantidadEsferas);
    }

    public void TalarArbol(int Madera){
        System.out.println("Talara en ArbolNavidad: "+Madera);
    }

    public void DibujarArbol(String Color){
        System.out.println("Dibujara en ArbolNavidad de color: "+Color);
    }


}
