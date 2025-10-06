package sesion1;

public class reservaMain {
    public static void main(String[] args) {
        reserva r1 = new reserva(1, "Andrea", 4);
        reserva r2 = new reserva(2, "Carlos", 2);
        reserva r3 = new reserva(3, "Lucía", 5);

        r1.mostrarInfo();
        System.out.println("Total a pagar: " + r1.calcularTotal(250));
        System.out.println("==========================");

        r2.mostrarInfo();
        System.out.println("Total a pagar: " + r2.calcularTotal(250));
        System.out.println("==========================");

        r3.mostrarInfo();
        System.out.println("Total a pagar: " + r3.calcularTotal(250));
        System.out.println("==========================");
    }
}
