package sesion1;

public class huespedMain {
    public static void main(String[] args) {
        huesped hu1 = new huesped("Andrea", 25, "Peruana");
        huesped hu2 = new huesped("Carlos", 17, "Mexicano");
        huesped hu3 = new huesped("Lucía", 30, "Argentina");

        hu1.mostrarInfo();
        System.out.println("¿Es mayor de edad? " + hu1.edad);
        System.out.println("============================");

        hu2.mostrarInfo();
        System.out.println("¿Es mayor de edad? " + hu2.edad);
        System.out.println("============================");

        hu3.mostrarInfo();
        System.out.println("¿Es mayor de edad? " + hu3.edad);
        System.out.println("============================");
    }
}
