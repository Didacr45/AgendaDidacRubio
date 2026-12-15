
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] ids = new int[10];
        String[] nombres = new String[10];

        int opcion = 0;
        int siguienteID = 1;

        do {
            System.out.println("Bienvenido a la agenda selecciona una opcion");
            System.out.println("  1. Crear un contacto");
            System.out.println("  2. Buscar contacto existente");
            System.out.println("  3. Crear informacion de un contacto existente");
            System.out.println("  4. Borrar un contacto ya existente");
            System.out.println("  5. Salir de la agenda");

            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {

                System.out.println("Has escogido la opcion crear un contacto");

                System.out.println("Introduce el nombre del contacto:");
                String nombre = sc.nextLine();

                for (int i = 0; i < ids.length; i++) {

                    if (ids[i] == 0) {

                        ids[i] = siguienteID;
                        nombres[i] = nombre;

                        System.out.println("Contacto creado:");
                        System.out.println("ID: " + ids[i]);
                        System.out.println("Nombre: " + nombres[i]);

                        siguienteID++;

                        break;
                    }
                }

            } else if (opcion == 2) {

                System.out.println("Has escogido la opcion buscar contacto existente");

                System.out.println("1. Mostrar todos los contactos");
                System.out.println("2. Mostrar un contacto por ID");

                int buscar = sc.nextInt();

                if (buscar == 1) {

                    for (int i = 0; i < ids.length; i++) {

                        if (ids[i] != 0) {
                            System.out.println("ID: " + ids[i]
                                    + " Nombre: " + nombres[i]);
                        }
                    }

                } else if (buscar == 2) {

                    System.out.println("Introduce el ID del contacto:");
                    int idBuscar = sc.nextInt();

                    boolean encontrado = false;

                    for (int i = 0; i < ids.length; i++) {

                        if (ids[i] == idBuscar) {

                            System.out.println("ID: " + ids[i]);
                            System.out.println("Nombre: " + nombres[i]);

                            encontrado = true;
                        }
                    }

                    if (encontrado == false) {
                        System.out.println("No existe ningun contacto con ese ID");
                    }

                } else {
                    System.out.println("Opcion no valida");
                }

            } else if (opcion == 3) {

                System.out.println("Has escogido la opcion crear informacion de un contacto existente");

            } else if (opcion == 4) {

                System.out.println("Has escogido la opcion borrar un contacto ya existente");

            } else if (opcion == 5) {

                System.out.println("Has escogido la opcion salir de la agenda");

            } else {

                System.out.println("Opcion no valida");
            }

        } while (opcion != 5);

    }
}