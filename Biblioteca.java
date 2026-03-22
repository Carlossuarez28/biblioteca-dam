public class Biblioteca {
    Libro[] libros = new Libro[10]; // Array para almacenar los libros
    int contador = 0; // Contador de libros agregados

    public void agregarLibro(Libro libro) {
        if (contador < libros.length) { // Comprueba que hay espacio
            libros[contador] = libro;   // Añade el libro al array
            contador++;                 // Incrementa el contador
        }
    }

    public void mostrarLibros() {
        System.out.println("CATALOGO DE LIBROS:");
        for (int i = 0; i < contador; i++) {
            System.out.println(libros[i].titulo + " - " + libros[i].autor);
        }
    }

    public void prestarLibro(int indice) {
        if (indice >= 0 && indice < contador) {
            System.out.println("Prestado: " + libros[indice].titulo);
        }
    }

    public void devolverLibro(String titulo) {
        System.out.println("Devuelto: " + titulo);
    }

}