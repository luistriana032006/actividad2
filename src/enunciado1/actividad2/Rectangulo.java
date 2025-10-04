package enunciado1.actividad2;


public class Rectangulo {

    
    public int calcularArea(int base, int altura) {
       
        return base * altura;
    }

    
    public int calcularPerimetro(int base, int altura) {
        int resultado = 2 * (base + altura);
        return resultado;
    }
}