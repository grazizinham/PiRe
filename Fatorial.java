public class Fatorial {

    public static long calcularFatorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        else {
            return n * calcularFatorial(n - 1);
        }
    }

    public static void main(String[] args) {
        int numero = 5;
        System.out.println("O fatorial de " + numero + " é: " + calcularFatorial(numero));
        numero = 0;
        System.out.println("O fatorial de " + numero + " é: " + calcularFatorial(numero));
    }
}