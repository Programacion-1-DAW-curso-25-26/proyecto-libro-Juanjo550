package BibliotecaBasic;

public class Main {

    public static void main(String[] args) {
        Libro libro1 = new Libro();
        libro1.titulo = "Quijote";
        libro1.autor = "Cervantes";
        libro1.numPaginas = 85;
        libro1.valoracion = 5;

        Libro libro2 = new Libro();
        libro2.titulo = "1984";
        libro2.autor = "Orwell";
        libro2.numPaginas = 65;
        libro2.valoracion = 2;

        libro1.mostrarInfo();
        libro2.mostrarInfo();
    }
}
