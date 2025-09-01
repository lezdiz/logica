package Prueba2;


/**
 * Write a description of class Pruebaencarpe here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Pruebaencarpe
{
    int edad;
    double altura;
    char inicialNombre;
    String nombreCompleto;
    //char estudiante; 'S','N'
    boolean isEstudiante; // true, false
    void setPropiedades(){ //establece el valor a las propiedades del objeto
        this.edad = 20;
        this.altura = 1.70;
        this.inicialNombre = 'L';
        this.nombreCompleto = "Lautaro Ledezma";
        this.isEstudiante = false;
    }
    void mostrarPropiedades(){
        System.out.println("Mi ficha personal:");
        System.out.print("Edad: " + this.edad);
    }
}
