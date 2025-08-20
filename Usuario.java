import java.util.ArrayList;

public class Usuario {
    String nombre;
    Integer idUsuario;
    ArrayList<Libro> librosPrestados = new ArrayList<>();

    public Usuario (String nombre, Integer idUsuario){
        this.nombre = nombre;
        this.idUsuario = idUsuario;
    }

    public void mostrarDatos() {
        System.out.println("------------------- Datos Del Usuario -------------------");
        System.out.println("Nombre de usuario:  " + this.nombre);
        System.out.println("Id de usuario: " + this.idUsuario);
        System.out.println("Los libros prestados del usuario " + this.nombre + " son: " + this.librosPrestados.size());
        System.out.println("-------------------------------------------------------");
    }

    public void agregarPrestamo(Libro libro) {
        if (librosPrestados.size() < 3){
            librosPrestados.add(libro);
        }else{
            System.out.println("No puede agregar más libros a su lista");
        }
    }

    public void devolverLibro(Libro libro) {
        librosPrestados.remove(libro);
    }
}
