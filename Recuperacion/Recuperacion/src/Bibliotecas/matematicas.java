package Bibliotecas;

public class matematicas {

    public static double sumar(double a, double b) {
        return a + b;
    }

    public static double restar(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        if (b == 0) {
            return 0;
        }
        return a / b;
    }

    public static double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    public static double raiz(double numero) {
        return Math.sqrt(numero);
    }

    public static double mayor(double a, double b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    
    public static double valorAbsoluto(double n) {
        return Math.abs(n);
    }

    public static void main(String[] args) {
        System.out.println(mayor(5, 4));
        System.out.println(valorAbsoluto(-8));
    }
}