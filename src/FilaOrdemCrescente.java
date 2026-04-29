// Questão 20 - Verificar se uma fila encadeada de inteiros está em ordem crescente

public class Q20_FilaOrdemCrescente {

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

    // Questão 20: verifica se a fila encadeada está em ordem estritamente crescente
    static boolean emOrdemCrescente() {
        if (cabeca == null || cabeca.proximo == null) return true; // vazia ou 1 elemento

        No atual = cabeca;
        while (atual.proximo != null) {
            if (atual.valor >= atual.proximo.valor) return false;
            atual = atual.proximo;
        }
        return true;
    }

    static void resetar() { cabeca = null; cauda = null; }

    public static void main(String[] args) {
        // Teste 1: crescente
        enfileirar(1); enfileirar(3); enfileirar(5); enfileirar(8); enfileirar(12);
        System.out.println("Fila [1, 3, 5, 8, 12] crescente? " + emOrdemCrescente()); // true

        resetar();

        // Teste 2: não crescente
        enfileirar(1); enfileirar(3); enfileirar(2); enfileirar(8);
        System.out.println("Fila [1, 3, 2, 8] crescente? " + emOrdemCrescente());     // false

        resetar();

        // Teste 3: decrescente
        enfileirar(10); enfileirar(7); enfileirar(4); enfileirar(1);
        System.out.println("Fila [10, 7, 4, 1] crescente? " + emOrdemCrescente());    // false

        resetar();

        // Teste 4: elementos iguais (não estritamente crescente)
        enfileirar(2); enfileirar(2); enfileirar(5);
        System.out.println("Fila [2, 2, 5] crescente? " + emOrdemCrescente());        // false
    }
}
