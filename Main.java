import java.util.Arrays;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;
        do {
            System.out.println("\n=========== MEMÓRIA E RECURSIVIDADE ===========");
            System.out.println("1 - Fatorial com raio-X da CALL STACK");
            System.out.println("2 - Pilha real da JVM (stack frames)");
            System.out.println("3 - StackOverflowError (sem caso base)");
            System.out.println("4 - Heap vs Stack");
            System.out.println("5 - Fibonacci: lento vs memoizado");
            System.out.println("6 - Recursivo vs Iterativo (fatorial)");
            System.out.println("7 - Mais exemplos (soma, inverter, potência, busca, Hanói)");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.hasNextInt() ? sc.nextInt() : 0;
            System.out.println();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite n (sugestão: 4): ");
                    int n = sc.nextInt();
                    int r = PilhaDeChamadas.fatorialRastreado(n);
                    System.out.println("\nResultado final: " + n + "! = " + r);
                }
                case 2 -> PilhaDeChamadas.mostrarPilhaReal(3);
                case 3 -> PilhaDeChamadas.demonstrarStackOverflow();
                case 4 -> HeapVsStack.demonstrar();
                case 5 -> comparaFibonacci();
                case 6 -> comparaFatorial();
                case 7 -> maisExemplos();
                case 0 -> System.out.println("Até a próxima!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void comparaFibonacci() {
        int n = 40;
        Recursividade.chamadasFibLento = 0;
        long ini = System.nanoTime();
        long r1 = Recursividade.fibonacciLento(n);
        long msLento = (System.nanoTime() - ini) / 1_000_000;

        Recursividade.chamadasFibMemo = 0;
        ini = System.nanoTime();
        long r2 = Recursividade.fibonacciMemo(n);
        long msMemo = (System.nanoTime() - ini) / 1_000_000;

        System.out.println("Fibonacci(" + n + ")");
        System.out.printf("  Lento    : %d  | %,d chamadas | %d ms%n",
                r1, Recursividade.chamadasFibLento, msLento);
        System.out.printf("  Memoizado: %d  | %,d chamadas | %d ms%n",
                r2, Recursividade.chamadasFibMemo, msMemo);
    }

    private static void comparaFatorial() {
        int n = 15;
        System.out.println("Recursivo : " + n + "! = " + Recursividade.fatorial(n));
        System.out.println("Iterativo : " + n + "! = " + Recursividade.fatorialIterativo(n));
        System.out.println("Mesma resposta, mas o recursivo usa " + n
                + " frames na pilha; o iterativo usa apenas 1.");
    }

    private static void maisExemplos() {
        int[] v = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        System.out.println("Array: " + Arrays.toString(v));
        System.out.println("Soma recursiva: " + Recursividade.somaArray(v, 0));
        System.out.println("inverter(\"Unipe\"): " + Recursividade.inverter("Unipe"));
        System.out.println("2^10 = " + Recursividade.potencia(2, 10));
        System.out.println("buscaBinaria(23) -> índice " + Recursividade.buscaBinaria(v, 23, 0, v.length - 1));
        System.out.println("buscaBinaria(7)  -> índice " + Recursividade.buscaBinaria(v, 7, 0, v.length - 1));

        System.out.println("\nTorre de Hanói com 3 discos:");
        Recursividade.movimentosHanoi = 0;
        Recursividade.hanoi(3, 'A', 'C', 'B', true);
        System.out.println("Total de movimentos: " + Recursividade.movimentosHanoi + " (2^3 - 1)");
    }
}
