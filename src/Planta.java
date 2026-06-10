import java.sql.SQLOutput;

// Clase madre
public class Planta {

    // Atributos
    String tipo;
    double tamano;
    int edad;

    // Constructor
    public Planta(String tipo, double tamano, int edad)  {
        this.tipo = tipo;
        this.tamano = tamano;
        this.edad = edad;
    }

    // Metodo para mostrar los datos
    public void MostrarDatos() {
        System.out.println("Tipo: " + tipo);
        System.out.println("Tamaño: " + tamano);
        System.out.println("Edad: " + edad + " meses");
    }
}
