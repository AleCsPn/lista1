// Questão 18 - Mostrar a quantidade de elementos da fila

public class Q18_QuantidadeElementos {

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

    // Questão 18: conta e retorna a quantidade de elementos
    static int quantidade() {
        int count = 0;
        No atual = cabeca;
        while (atual != null) {
            count++;
            atual = atual.proximo;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println("Fila vazia — quantidade: " + quantidade()); // 0

        enfileirar(11);
        enfileirar(22);
        enfileirar(33);
        enfileirar(44);
        enfileirar(55);

        System.out.println("Após 5 inserções — quantidade: " + quantidade()); // 5
    }
}
