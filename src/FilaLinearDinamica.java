// Questão 16 - Retornar a posição de um valor na fila linear dinâmica

public class Q16_FilaLinearDinamica {

    static class No {
        int valor;
        No proximo;

        No(int valor) {
            this.valor = valor;
            this.proximo = null;
        }
    }

    static No cabeca = null;
    static No cauda = null;

    static void enfileirar(int valor) {
        No novo = new No(valor);
        if (cauda == null) {
            cabeca = cauda = novo;
        } else {
            cauda.proximo = novo;
            cauda = novo;
        }
    }

    // Questão 16: retorna a posição (0-based) do valor na fila dinâmica, ou -1 se não encontrado
    static int posicao(int valor) {
        No atual = cabeca;
        int pos = 0;
        while (atual != null) {
            if (atual.valor == valor) return pos;
            atual = atual.proximo;
            pos++;
        }
        return -1;
    }

    public static void main(String[] args) {
        enfileirar(5);
        enfileirar(12);
        enfileirar(30);
        enfileirar(47);
        enfileirar(63);

        System.out.println("Fila: 5 → 12 → 30 → 47 → 63");
        System.out.println("Posição do 30:  " + posicao(30));  // 2
        System.out.println("Posição do 5:   " + posicao(5));   // 0
        System.out.println("Posição do 99:  " + posicao(99));  // -1
    }
}
