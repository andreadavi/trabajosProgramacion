package sesion1;

public class hotelMain {
    public static void main(String[] args) {
        hotel h1 = new hotel("Gran Sol", "Av. Central 123", 5);
        hotel h2 = new hotel("Luna Azul", "Calle Sur 45", 3);
        hotel h3 = new hotel("Oasis", "Av. Norte 99", 4);

        h1.mostrarInfo();
        System.out.println("¿Es de lujo? " + h1.esLujo());
        System.out.println("=====================");

        h2.mostrarInfo();
        System.out.println("¿Es de lujo? " + h2.esLujo());
        System.out.println("======================");

        h3.mostrarInfo();
        System.out.println("¿Es de lujo? " + h3.esLujo());
        System.out.println("=======================");

    }
}
