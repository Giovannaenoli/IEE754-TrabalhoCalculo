public class Calculadora {

    // Metodo para converter o numero decimal para binario IEEE 754
    public static String converter(float n) {
        if (n == 0) return "0 00000000 00000000000000000000000";

        // Define o bit de sinal
        int sinal = (n > 0) ? 0 : 1;
        float num = Math.abs(n);

        // Separa a parte inteira da fracionaria
        int inteira = (int) num;
        float frac = num - inteira;

        // Converte a parte inteira para binario
        String binInt = Integer.toBinaryString(inteira);

        // Converte a parte fracionaria multiplicando por 2
        StringBuilder binFrac = new StringBuilder();
        float temp = frac;
        for (int i = 0; i < 30; i++) {
            temp *= 2;
            int bit = (int) temp;
            binFrac.append(bit);
            temp -= bit;
        }

        int expoente;
        String mantissa;

        // Faz a normalizacao (anda com a virgula)
        if (inteira > 0) {
            expoente = binInt.length() - 1;
            mantissa = binInt.substring(1) + binFrac.toString();
        } else {
            // Se for 0.xxx, procura o primeiro bit 1
            int p1 = binFrac.indexOf("1");
            expoente = -(p1 + 1);
            mantissa = binFrac.substring(p1 + 1);
        }

        // Calcula o expoente com o bias de 127
        int expBias = expoente + 127;
        String binExp = Integer.toBinaryString(expBias);

        // Garante que o expoente tenha 8 bits
        while (binExp.length() < 8) binExp = "0" + binExp;
        if (binExp.length() > 8) binExp = binExp.substring(binExp.length() - 8);

        // Garante que a mantissa tenha 23 bits
        if (mantissa.length() > 23) {
            mantissa = mantissa.substring(0, 23);
        } else {
            while (mantissa.length() < 23) mantissa += "0";
        }

        return sinal + " " + binExp + " " + mantissa;
    }
}
