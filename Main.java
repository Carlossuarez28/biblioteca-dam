public class Main {
    public static void main(String[] args) {

        // Crear biblioteca
        Biblioteca biblioteca = new Biblioteca();

        // Crear libros
        Libro libro1 = new Libro("Don Quijote", "Cervantes");
        Libro libro2 = new Libro("1984", "Orwell");
        Libro libro3 = new Libro("El Principito", "Saint-Exupéry");

        // Añadir libros
        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro3);

        // Mostrar catálogo inicial
        System.out.println("Catálogo inicial:");
        biblioteca.mostrarLibros();

        // Prestar un libro
        biblioteca.prestarLibro(1); // 1984

        // Devolver un libro
        biblioteca.devolverLibro("1984");

        // Mostrar catálogo final
        System.out.println("\nCatálogo final:");
        biblioteca.mostrarLibros();
    }
}