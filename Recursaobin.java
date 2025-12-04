public class Recursaobin {
    private static int binarioParaDecimalRecursivo(String binario, int potencia) {
        if (binario.isEmpty()) {
            return 0;
        }
        int ultimoIndice = binario.length() - 1;
        char ultimoDigitoChar = binario.charAt(ultimoIndice);
        int ultimoDigito = ultimoDigitoChar - '0'; 
        int valorDecimal = ultimoDigito * (int) Math.pow(2, potencia);
        String restoBinario = binario.substring(0, ultimoIndice);

        return valorDecimal + binarioParaDecimalRecursivo(restoBinario, potencia + 1);
    }

    public static int binarioParaDecimal(String binario) {
        return binarioParaDecimalRecursivo(binario, 0);
    }

    public static void main(String[] args) {
        String binario1 = "1011";
        String binario2 = "1000"; 

        System.out.println("Binário " + binario1 + " em decimal é: " + binarioParaDecimal(binario1));
        System.out.println("Binário " + binario2 + " em decimal é: " + binarioParaDecimal(binario2));
    }
}