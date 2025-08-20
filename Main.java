import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca informacion = new Biblioteca();

        int menu;
        do{
            System.out.println("\n--- Menú de Gestión de Biblioteca ---");
            System.out.println("1. Registrar un libro");
            System.out.println("2. Registrar un usuario");
            System.out.println("3. Mostrar libros disponibles");
            System.out.println("4. Mostrar usuarios");
            System.out.println("5. Prestar libro");
            System.out.println("6. Devolver libro");
            System.out.println("7. Mostrar historial de préstamos");
            System.out.println("8. Salir del menú");
            System.out.print("Opción Ingresada: ");
            menu = scanner.nextInt();
            scanner.nextLine();

            switch (menu) {
                case 1:
                    System.out.println("Ingrese el nombre del título: ");
                    String titulo = scanner.nextLine();
                    System.out.println("Nombre del autor: ");
                    String autor = scanner.nextLine();
                    System.out.println("Código del libro: ");
                    int codigo = scanner.nextInt();
                    System.out.println("Libro disponible (true/false): ");
                    boolean disponible = scanner.nextBoolean();
                    informacion.registrarLibro(titulo, autor, codigo, disponible);
                    break;

                case 2:
                    System.out.println("Ingrese nombre del usuario: ");
                    String nombre = scanner.nextLine();
                    System.out.println("Id del usuario: ");
                    int idUsuario = scanner.nextInt();
                    informacion.registrarUsuario(nombre, idUsuario);
                    break;

                case 3:
                    informacion.mostrarLibrosDisponibles();
                    break;

                case 4:
                    informacion.mostrarUsuarios();
                    break;

                case 5:
                    informacion.prestarLibro();
                    break;

                case 6:
                    informacion.devolverLibro();
                    break;

                case 7:
                    informacion.mostrarHistorialPrestamos();
                    break;

                case 8:
                    System.out.println("Saliendo del menú...");
                    break;

                default:
                    System.out.println("Opción no válida");
                    break;
            }
        }while (menu != 8);
        scanner.close();
    }
}
