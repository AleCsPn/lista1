// Questão 17 - Apresentar o último elemento da fila

public class Q17_UltimoElemento {

    static class No {
        int valor;
        No proximo;
        No(int v) { this.valor = v; }
    }

    static No cabeca = null;
    static No cauda = null;

    static void enfileirar(int valor) {
        No novo = new No(valor);
        if (cauda == null) { cabeca = cauda = novo; }
        else { cauda.proximo = novo; cauda = novo; }
    }

    // Questão 17: retorna o último elemento da fila
    static int ultimo() {
        if (cauda == null) throw new RuntimeException("Fila vazia!");
        return cauda.valor;
    }

    public static void main(String[] args) {
        enfileirar(8);
        enfileirar(15);
        enfileirar(27);
        enfileirar(34);

        System.out.println("Fila: 8 → 15 → 27 → 34");
        System.out.println("Último elemento: " + ultimo()); // 34
    }
}
