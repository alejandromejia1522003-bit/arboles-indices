import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        ArbolAVL arbol = new ArbolAVL();
        arbol.crearIndice();

        int opcion;

        do {
            System.out.println("\n1. Insertar estudiante");
            System.out.println("2. Mostrar estudiantes");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Carnet: ");
                    String carnet = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Direccion: ");
                    String direccion = sc.nextLine();

                    System.out.print("Genero: ");
                    String genero = sc.nextLine();

                    Estudiante e = new Estudiante(carnet, nombre, direccion, genero);
                    arbol.insertarEstudiante(e);
                    break;

                case 2:
                    arbol.mostrarTodo(arbol.raiz);
                    break;

                case 3:
                    System.out.println("Fin del programa.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 3);
    }
}