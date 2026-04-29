// Questão 15 - Verificar se um elemento existe em uma fila circular estática

public class Q15_FilaCircularEstatica {

    static final int CAPACIDADE = 10;
    static int[] fila = new int[CAPACIDADE];
    static int inicio = 0, fim = 0, tamanho = 0;

    // Enfileira um elemento
    static boolean enfileirar(int valor) {
        if (tamanho == CAPACIDADE) return false; // fila cheia
        fila[fim] = valor;
        fim = (fim + 1) % CAPACIDADE;
        tamanho++;
        return true;
    }

    // Questão 15: verifica se elemento existe na fila circular estática
    static boolean existe(int valor) {
        for (int i = 0; i < tamanho; i++) {
            int pos = (inicio + i) % CAPACIDADE;
            if (fila[pos] == valor) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        enfileirar(10);
        enfileirar(25);
        enfileirar(37);
        enfileirar(42);
        enfileirar(58);

        System.out.println("Fila circular estática:");
        for (int i = 0; i < tamanho; i++) {
            System.out.print(fila[(inicio + i) % CAPACIDADE] + " ");
        }
        System.out.println();

        System.out.println("37 existe? " + existe(37));  // true
        System.out.println("99 existe? " + existe(99));  // false
    }
}
