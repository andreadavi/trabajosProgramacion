package telefono;

public class telefono {
    //atributos
    String marca;
    int numero;
    int nivelBateria;

    //constructor
    public telefono(String marca, int numero, int nivelBateria) {
        this.marca = marca;
        this.numero = numero;
        this.nivelBateria = nivelBateria;
        }
    //metodo de hacer llamada
    public void hacerLlamada(){
        if (nivelBateria > 0){
            nivelBateria -=0;
            System.out.println("realizar llamada. bateria actual: " + nivelBateria + "%");

        }else {
            System.out.println("bateria baja no puede realizar la llamada");
        }

    }
    // metodo para cargar
    public void cargarTelefeno(){
        nivelBateria = 100;
        System.out.println("telefono cargado al 100% ");
    }
    // metodo para mostrar la informacio
    public void mostrarInfo(){
        System.out.println("marca" +marca+ "numero" +numero+ "bateria" +nivelBateria+ "&");
    }
}



