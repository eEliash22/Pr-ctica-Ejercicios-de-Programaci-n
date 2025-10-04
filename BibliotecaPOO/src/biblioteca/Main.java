package biblioteca;

public class Main {
    public static void main(String[] args) {
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967);
        Usuario usuario1 = new Usuario("Elias", "2025001");

        usuario1.solicitarPrestamo(libro1);
        usuario1.solicitarPrestamo(libro1);
        usuario1.solicitarDevolucion(libro1);
        usuario1.solicitarDevolucion(libro1);
    }
}
