package BibliotecaBasic;

public class Libro {
    public String titulo;
    public String autor;
    public int numPaginas;
    public int valoracion;

    public void mostrarInfo() {
        System.out.println("El libro '" + titulo + "' de " + autor + " tiene " + numPaginas + " paginas y valoracion " + valoracion);
    }
}
