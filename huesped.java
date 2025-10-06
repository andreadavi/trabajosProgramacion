package sesion1;

public class huesped {
    //atributos
    String nombre;
    int edad;
    String nacionalidad;
    //constructor

    public huesped(String nombre, int edad, String nacionalidad) {
        this.nombre = nombre;
        this.edad = edad;
        this.nacionalidad = nacionalidad;
    }
    //metodo
     void mostrarInfo() {
        System.out.println("Huésped: " + nombre + " - Edad: " + edad + " - Nacionalidad: " + nacionalidad);
    }

     void actualizarNacionalidad(String nuevaNacionalidad) {
        this.nacionalidad = nuevaNacionalidad;
    }

    public boolean esMayorDeEdad() {
        return edad >= 18;
    }

}
