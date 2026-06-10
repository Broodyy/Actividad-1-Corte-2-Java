import java.util.Scanner;

public class Main {
    public static void main (String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("¿Que tipo de ser vivo quiere registrar?");
        String tipo_ser_vivo = teclado.nextLine();

        if (tipo_ser_vivo.equals("Planta")) {

            String opcion = "";

            while (!opcion.equals("no")) {

                System.out.println("¿Cuantas plantas quiere registrar?");
                int n = teclado.nextInt();

                Planta[] plantas = new Planta[n];

                teclado.nextLine();

                for (int i=0; i < n; i++) {
                    System.out.println("Ingrese el tipo de planta: ");
                    String tipo = teclado.nextLine();

                    System.out.print("Ingrese el tamaño de la planta (cm): ");
                    double tamano = teclado.nextDouble();

                    System.out.print("Ingrese la edad de la planta (meses): ");
                    int edad = teclado.nextInt();
                    teclado.nextLine();

                    Planta planta1 = new Planta(tipo, tamano, edad);
                    plantas[i] = new Planta(tipo, tamano, edad);
                }

                for (int i=0; i < n; i++) {
                    System.out.println("--- Planta " + (i + 1) + " ---");
                    plantas[i].MostrarDatos();
                }

                System.out.println("¿Desea seguir registrando plantas?");
                opcion = teclado.nextLine();
            }
        }

        else if (tipo_ser_vivo.equals("Animal")) {

            String opcion = "";

            while (!opcion.equals("no")) {

                System.out.println("¿Cuantas animales quiere registrar?");
                int n = teclado.nextInt();

                Animal[] animales = new Animal[n];

                teclado.nextLine();

                for (int i=0; i < n; i++) {
                    System.out.println("Ingrese el tipo de animal: ");
                    String tipo = teclado.nextLine();

                    System.out.print("Ingrese el tamaño del animal (cm): ");
                    double tamano = teclado.nextDouble();

                    System.out.print("Ingrese la edad del animal (años): ");
                    int edad = teclado.nextInt();
                    teclado.nextLine();

                    Animal animal1 = new Animal(tipo, tamano, edad);
                    animales[i] = new Animal(tipo, tamano, edad);
                }

                for (int i=0; i < n; i++) {
                    System.out.println("--- Animal " + (i + 1) + " ---");
                    animales[i].MostrarDatos();
                }

                System.out.println("¿Desea seguir registrando plantas?");
                opcion = teclado.nextLine();
            }
        }

        else System.out.println("Entrada no aceptada");

    }
}
