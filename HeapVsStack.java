public class HeapVsStack {

    static class Pessoa {
        String nome;
        int idade;
        Pessoa(String nome, int idade) { this.nome = nome; this.idade = idade; }
        @Override public String toString() { return nome + " (" + idade + ")"; }
    }

    static void mudaPrimitivo(int x) {
        x = 99;
    }

    static void mudaObjeto(Pessoa p) {
        p.nome = "Alterada";
    }

    static void trocaReferencia(Pessoa p) {
        p = new Pessoa("Nova", 1);
    }

    public static void demonstrar() {
        System.out.println("--- 1) Primitivo (STACK) ---");
        int numero = 10;
        mudaPrimitivo(numero);
        System.out.println("  numero depois do método = " + numero + "  (continua 10)");

        System.out.println("\n--- 2) Objeto (HEAP) + referência (STACK) ---");
        Pessoa a = new Pessoa("Maria", 20);   // 'a' na stack -> objeto no heap
        Pessoa b = a;                         // 'b' copia a referência: MESMO objeto
        b.nome = "Joana";
        System.out.println("  a = " + a + " | b = " + b + "  (os dois mudaram!)");
        System.out.println("  a == b ? " + (a == b) + "  (mesma referência)");
        System.out.println("  hash a = " + System.identityHashCode(a)
                + " | hash b = " + System.identityHashCode(b));

        System.out.println("\n--- 3) Passando objeto para método ---");
        Pessoa c = new Pessoa("Carlos", 30);
        mudaObjeto(c);
        System.out.println("  depois de mudaObjeto:     c = " + c + "  (mudou)");
        trocaReferencia(c);
        System.out.println("  depois de trocaReferencia: c = " + c + "  (não mudou)");

        System.out.println("\n--- 4) Uso de memória do HEAP ---");
        Runtime rt = Runtime.getRuntime();
        long antes = (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
        int[] grande = new int[20_000_000];
        grande[0] = 1;
        long depois = (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
        System.out.println("  Heap usado antes : ~" + antes + " MB");
        System.out.println("  Heap usado depois: ~" + depois + " MB (array de 20 milhões de ints)");

        System.out.println("\n--- 5) Garbage Collector ---");
        grande = null;
        System.gc();
        long aposGC = (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
        System.out.println("  Heap usado após GC: ~" + aposGC + " MB  (array virou lixo)");
    }
}
