package sesion1;

public class habitacion {
    //atributos
    int numero;
    String tipo;
    double precioxNoche;
    //constructor

    public habitacion(int numero, String tipo, double precioxNoche) {
        this.numero = numero;
        this.tipo = tipo;
        this.precioxNoche = precioxNoche;
    }
    //metodos
    void mostrarInfo (){
        System.out.println("habitacion #"+ numero + " - tipo: "+ tipo + " - precio/noche: "+ precioxNoche);
    }
    void actualizarPrecio(double nuevoPrecio){
        this.precioxNoche = nuevoPrecio;
    }
    public double calacularPrecio(int noches){
        return precioxNoche * noches;
    }
}
