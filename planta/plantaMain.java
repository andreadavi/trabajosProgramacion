package planta;

public class plantaMain {
    public static void main(String[] args) {

        planta planta1 = new planta("rosa","flor", 25);
        planta planta2 = new planta("girasol","flor", 55);

        planta1.mostrarInfo();
        System.out.println("estado inicial: ");

        planta1.exponerSol();
        System.out.println("exponiendo al sol");

        planta1.regarPlanta();
        System.out.println("regando la planta");

        planta1.mostrarInfo();
        System.out.println("estado final");
    }
}
