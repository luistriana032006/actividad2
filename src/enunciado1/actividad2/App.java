package enunciado1.actividad2;
import java.util.Scanner;
public class App {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Calculadora de Área y Perímetro de Rectángulos ===");

        
        System.out.print("Introduce el valor de la base: ");
        int baseUsuario = scanner.nextInt();

        System.out.print("Introduce el valor de la altura: ");
        int alturaUsuario = scanner.nextInt();

        
        Rectangulo miRectangulo = new Rectangulo();

        int area = miRectangulo.calcularArea(baseUsuario, alturaUsuario);
        int perimetro = miRectangulo.calcularPerimetro(baseUsuario, alturaUsuario);

        
        System.out.println("\n--- Resultados ---");
        System.out.println("El área del rectángulo es: " + area);
        System.out.println("El perímetro del rectángulo es: " + perimetro);

       
        scanner.close();
    }
}

