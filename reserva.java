package sesion1;

public class reserva {
    //atributo
    int id;
    String nocheHuesped;
    int noche;
    //constructor

    public reserva(int id, String nocheHuesped, int noche) {
        this.id = id;
        this.nocheHuesped = nocheHuesped;
        this.noche = noche;
    }
    //metodo
    public void mostrarInfo() {
        System.out.println("Reserva #" + id + " - Huésped: " + nocheHuesped + " - Noches: " + noche);
    }

    public void cambiarNoches(int nuevasNoches) {
        this.noche = nuevasNoches;
    }

    public double calcularTotal(double precioNoche) {
        return precioNoche * noche;
    }
}
