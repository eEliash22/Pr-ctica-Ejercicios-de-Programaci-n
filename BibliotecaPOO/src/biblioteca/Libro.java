package biblioteca;

public class Libro {
    private String titulo;
    private String autor;
    private int año;
    private boolean prestado;

    public Libro(String titulo, String autor, int año) {
        this.titulo = titulo;
        this.autor = autor;
        this.año = año;
        this.prestado = false;
    }

    public void prestar() {
        if (!prestado) {
            prestado = true;
            System.out.println("Libro prestado: " + titulo);
        } else {
            System.out.println("El libro ya está prestado.");
        }
    }

    public void devolver() {
        if (prestado) {
            prestado = false;
            System.out.println("Libro devuelto: " + titulo);
        } else {
            System.out.println("El libro no estaba prestado.");
        }
    }

    public boolean isPrestado() {
        return prestado;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAño() {
        return año;
    }
}
