package sesion1;

public class habitacionMain {
    public static void main(String[] args) {

        habitacion habitacion1 = new habitacion(101, "suite", 250);
        habitacion habitacion2 = new habitacion(102, "doble", 150);
        habitacion habitacion3 = new habitacion(103, "individual", 100);

        habitacion1.mostrarInfo();
        System.out.println("Costo 3 noches: $" + habitacion1.precioxNoche);
        System.out.println("==================================");
        habitacion2.mostrarInfo();
        System.out.println("Costo 3 noches: $" + habitacion2.precioxNoche);
        System.out.println("==================================");
        habitacion3.mostrarInfo();
        System.out.println("Costo 3 noches: $" + habitacion3.precioxNoche);
        System.out.println("==================================");




    }
}
