public class Recursividade {

    public static long chamadasFibLento = 0;
    public static long chamadasFibMemo = 0;
    public static long movimentosHanoi = 0;

    public static long fatorial(int n) {
        if (n <= 1) return 1;
        return n * fatorial(n - 1);\
    }

    public static long fatorialIterativo(int n) {
        long resultado = 1;
        for (int i = 2; i <= n; i++) resultado *= i;
        return resultado;
    }

    public static long fibonacciLento(int n) {
        chamadasFibLento++;
        if (n <= 1) return n;\
        return fibonacciLento(n - 1) + fibonacciLento(n - 2);
    }

    public static long fibonacciMemo(int n) {
        long[] memo = new long[n + 1];
        java.util.Arrays.fill(memo, -1);
        return fibMemo(n, memo);
    }

    private static long fibMemo(int n, long[] memo) {
        chamadasFibMemo++;
        if (n <= 1) return n;
        if (memo[n] != -1) return memo[n];
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    public static int somaArray(int[] a, int i) {
        if (i == a.length) return 0;
        return a[i] + somaArray(a, i + 1);
    }

    public static String inverter(String s) {
        if (s.length() <= 1) return s;
        return inverter(s.substring(1)) + s.charAt(0);
    }

    public static long potencia(long base, int exp) {
        if (exp == 0) return 1;
        long metade = potencia(base, exp / 2);
        if (exp % 2 == 0) return metade * metade;
        return metade * metade * base;
    }

    public static int buscaBinaria(int[] a, int alvo, int ini, int fim) {
        if (ini > fim) return -1;
        int meio = (ini + fim) / 2;
        if (a[meio] == alvo) return meio;
        if (alvo < a[meio]) return buscaBinaria(a, alvo, ini, meio - 1);
        return buscaBinaria(a, alvo, meio + 1, fim);
    }

    public static void hanoi(int n, char origem, char destino, char auxiliar, boolean imprimir) {
        if (n == 0) return;
        hanoi(n - 1, origem, auxiliar, destino, imprimir);
        movimentosHanoi++;
        if (imprimir) System.out.println("  Move disco " + n + ": " + origem + " -> " + destino);
        hanoi(n - 1, auxiliar, destino, origem, imprimir);
    }
}
