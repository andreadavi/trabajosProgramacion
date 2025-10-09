package telefono;

public class TelefonoMain {
    public static void main(String[] args) {
        telefono telefono1 = new telefono("apple", 906745672, 45);
        telefono telefono2 = new telefono("redmi", 912562472, 90);
        telefono telefono3 = new telefono("honor", 911569012, 36);

        telefono1.mostrarInfo();
        System.out.println("esta iniciando: " + telefono1.marca);

        telefono1.hacerLlamada();
        System.out.println("realizar una llamada: " + telefono1.numero);

        telefono1.cargarTelefeno();
        System.out.println("esta cargando el telefono: " + telefono1.nivelBateria);
    }


}
