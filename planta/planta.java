package planta;

public class planta {
    //atributo
    String nombre;
    String tipo;
    int nivelAgua;

    //contructor


    public planta(String nombre, String tipo, int nivelAgua) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivelAgua = nivelAgua;
    }
    //metodo para regar la planta
    void regarPlanta(){
        nivelAgua += 10;
        System.out.println("riega la planta - nivel de agua: " + nivelAgua);
    }
    //metodo exponerlo al sol
    public void exponerSol(){
        if (nivelAgua >0){
            nivelAgua -= 5;
            System.out.println("tu planta tomo sol - nivel de agua: "+nivelAgua);
        }else{
            System.out.println("tu nesesita urgente agua: ");
        }
    }
    //mostrar informacion
    public void mostrarInfo(){
        System.out.println("informacion de la planta");
        System.out.println("nombre: " +nombre);
        System.out.println("tipo: "+tipo);
        System.out.println("nivel de agua:  " +nivelAgua + "%");
    }



}
