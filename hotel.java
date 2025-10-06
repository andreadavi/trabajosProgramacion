package sesion1;

public class hotel {
    //atributos
    String nombre;
    String direccion;
    int estrellas;

    // constructor

    public hotel(String nombre, String direccion, int estrellas) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.estrellas = estrellas;
    }
    public static void main(String[] args) {

    }

    //metodos
    void mostrarInfo(){
        System.out.println("hotel: "+ nombre + " - direccion: "
                + direccion +  "- estrellas: "+ estrellas);

    }
    void actualizarEstrellas (int nuevasEstrellas){
        this.estrellas = nuevasEstrellas;
    }

    public boolean esLujo(){
        return estrellas>=4;
    }



}
