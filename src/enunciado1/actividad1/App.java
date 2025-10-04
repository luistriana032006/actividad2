package enunciado1.actividad1;
 import java.util.Scanner; // Importamos la clase Scanner para poder leer datos del teclado.


public class App {
// Archivo: Main.java

    public static void main(String[] args) {
        // 1. Creamos un objeto de la clase Scanner para leer la entrada del usuario.
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== Registro de Estudiantes ===");

        // 2. Pedimos al usuario que ingrese la información.
        System.out.print("Por favor, introduce el nombre del estudiante: ");
        String nombre = teclado.nextLine();

        System.out.print("Introduce la edad: ");
        int edad = teclado.nextInt();
        teclado.nextLine(); // ¡Importante! Consumimos el salto de línea que dejó nextInt().

        System.out.print("Introduce la carrera: ");
        String carrera = teclado.nextLine();

        // 3. Creamos un objeto (una instancia) de nuestra clase Estudiante.
        Estudiante estudiante1 = new Estudiante();

        // 4. Llamamos al método del objeto y le pasamos los datos que recolectamos.
        // El objeto 'estudiante1' ahora ejecutará la acción definida en mostrarDatos().
        estudiante1.mostrarDatos(nombre, edad, carrera);

        // Cerramos el objeto Scanner para liberar recursos.
        teclado.close();
    }
}


