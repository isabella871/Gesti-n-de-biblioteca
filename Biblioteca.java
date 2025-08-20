import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {
    ArrayList<Libro> listaLibros = new ArrayList<>();
    ArrayList<Usuario> listaUsuarios = new ArrayList<>();
    ArrayList<String> registroPrestamos = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    public void registrarLibro(String titulo, String autor, Integer codigo, Boolean disponible){
        Libro libro = new Libro(titulo, autor, codigo, disponible);
        listaLibros.add(libro);
        System.out.println("El libro " + titulo + " ha sido registrado");
    }

    public void registrarUsuario(String nombre, Integer idUsuario){
        Usuario usuario = new Usuario(nombre, idUsuario);
        listaUsuarios.add(usuario);
        System.out.println("El usuario " + nombre + " ha sido registrado");
    }

    public void prestarLibro(){
        System.out.println("Ingrese el id del usuario: ");
        int idUsuario = scanner.nextInt();
        scanner.nextLine();

        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.println("Ingrese el código del libro: ");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        Libro libro = buscarLibro(codigo);
        if (libro == null || !libro.disponible) {
            System.out.println("Libro no disponible o no encontrado.");
            return;
        }

        usuario.agregarPrestamo(libro);
        libro.marcarPrestado();
        registroPrestamos.add("Usuario " + usuario.nombre + " prestó el libro " + libro.titulo);
        System.out.println("El libro ha sido prestado exitosamente.");
    }

    public void devolverLibro(){
        System.out.println("Ingrese el id del usuario: ");
        int idUsuario = scanner.nextInt();
        scanner.nextLine();

        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.println("Ingrese el código del libro a devolver: ");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        Libro libro = buscarLibro(codigo);
        if (libro == null) {
            System.out.println("Libro no encontrado.");
            return;
        }

        usuario.devolverLibro(libro);
        libro.marcarDisponible();
        registroPrestamos.add("Usuario " + usuario.nombre + " devolvió el libro " + libro.titulo);
        System.out.println("El libro ha sido devuelto exitosamente.");
    }

    public void mostrarLibrosDisponibles(){
        for (Libro libro: listaLibros){
            if (libro.disponible){
                libro.mostrarDatos();
            }
        }
    }

    public void mostrarUsuarios(){
        if (listaUsuarios.isEmpty()){
            System.out.println("Aún no se encuentran usuarios registrados");
        }else{
            for (Usuario usuario: listaUsuarios){
                usuario.mostrarDatos();
            }
        }
    }

    public void mostrarHistorialPrestamos(){
        if (registroPrestamos.isEmpty()) {
            System.out.println("No hay préstamos registrados.");
        } else {
            System.out.println("----- Historial de Préstamos -----");
            for (String registro : registroPrestamos) {
                System.out.println(registro);
            }
        }
    }

    // Métodos auxiliares
    private Usuario buscarUsuario(int idUsuario){
        for (Usuario u : listaUsuarios) {
            if (u.idUsuario.equals(idUsuario)) {
                return u;
            }
        }
        return null;
    }

    private Libro buscarLibro(int codigo){
        for (Libro l : listaLibros) {
            if (l.codigo.equals(codigo)) {
                return l;
            }
        }
        return null;
    }
}
