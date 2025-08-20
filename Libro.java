public class Libro {
    String titulo;
    String autor;
    Integer codigo;
    Boolean disponible;

    public Libro(String titulo, String autor, Integer codigo, Boolean disponible){
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.disponible = disponible;
    }

    public void mostrarDatos(){
        System.out.println("------------------- Datos Del Libro -------------------");
        System.out.println("El titulo del libro es: " + this.titulo);
        System.out.println("El autor de " + this.titulo + " es: " + this.autor);
        System.out.println("Código del libro " + this.titulo + " es: "+ this.codigo);
        System.out.println("El estado del libro " + this.titulo + " : " + this.disponible);
        System.out.println("-------------------------------------------------------");
    }

    public void marcarPrestado() {
        this.disponible = false;
    }

    public void marcarDisponible() {
        this.disponible = true;
    }
}
