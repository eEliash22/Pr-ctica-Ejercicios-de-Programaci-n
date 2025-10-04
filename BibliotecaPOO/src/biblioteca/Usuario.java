package biblioteca;

public class Usuario {
    private String nombre;
    private String carnet;

    public Usuario(String nombre, String carnet) {
        this.nombre = nombre;
        this.carnet = carnet;
    }

    public void solicitarPrestamo(Libro libro) {
        libro.prestar();
    }

    public void solicitarDevolucion(Libro libro) {
        libro.devolver();
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarnet() {
        return carnet;
    }
}
