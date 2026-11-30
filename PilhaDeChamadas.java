/**
 * PilhaDeChamadas.java
 * Mostra, na tela, o que acontece na CALL STACK durante a recursão.
 * Cada chamada de método cria um "stack frame" (quadro) com seus parâmetros
 * e variáveis locais. Ao retornar, o frame é desempilhado.
 */
public class PilhaDeChamadas {

    private static int profundidade = 0;   // usado só para indentar a saída

    private static void log(String msg) {
        System.out.println("  ".repeat(profundidade) + msg);
    }

    // ---------------------------------------------------------------
    // Fatorial com "raio-X" da pilha
    // ---------------------------------------------------------------
    public static int fatorialRastreado(int n) {
        log("EMPILHA   fatorial(" + n + ")   [profundidade " + profundidade + "]");
        profundidade++;

        int resultado;
        if (n <= 1) {
            log("CASO BASE: retorna 1");
            resultado = 1;
        } else {
            log("n=" + n + " fica ESPERANDO fatorial(" + (n - 1) + ") responder...");
            resultado = n * fatorialRastreado(n - 1);
        }

        profundidade--;
        log("DESEMPILHA fatorial(" + n + ") = " + resultado);
        return resultado;
    }

    // ---------------------------------------------------------------
    // Pilha REAL da JVM: imprime os frames existentes naquele momento
    // ---------------------------------------------------------------
    public static void mostrarPilhaReal(int n) {
        if (n == 0) {
            System.out.println("  Frames na pilha agora (topo primeiro):");
            StackTraceElement[] frames = Thread.currentThread().getStackTrace();
            // índice 0 é o próprio getStackTrace(); começamos do 1
            for (int i = 1; i < frames.length; i++) {
                System.out.println("    " + frames[i].getMethodName()
                        + "  (linha " + frames[i].getLineNumber() + ")");
            }
            return;
        }
        mostrarPilhaReal(n - 1);
    }

    // ---------------------------------------------------------------
    // STACK OVERFLOW: recursão SEM caso base
    // ---------------------------------------------------------------
    private static int contador = 0;

    private static void semCasoBase() {
        contador++;
        semCasoBase();   // nunca para! Cada chamada consome mais um frame
    }

    public static void demonstrarStackOverflow() {
        contador = 0;
        try {
            semCasoBase();
        } catch (StackOverflowError e) {
            System.out.println("  StackOverflowError capturado!");
            System.out.println("  A pilha estourou depois de ~" + contador + " chamadas.");
            System.out.println("  (o número exato varia conforme a JVM / tamanho da pilha)");
        }
    }
}
