// Questão 21 - Mostrar o topo de uma pilha com estrutura encadeada

public class Q21_TopoPilhaEncadeada {

    static class No {
        int valor;
        No abaixo;

        No(int valor, No abaixo) {
            this.valor = valor;
            this.abaixo = abaixo;
        }
    }

    static No topo = null;

    static void empilhar(int valor) {
        topo = new No(valor, topo);
    }

    static int desempilhar() {
        if (topo == null) throw new RuntimeException("Pilha vazia!");
        int valor = topo.valor;
        topo = topo.abaixo;
        return valor;
    }

    // Questão 21: retorna o valor no topo sem remover
    static int mostrarTopo() {
        if (topo == null) throw new RuntimeException("Pilha vazia — sem topo para mostrar!");
        return topo.valor;
    }

    static void imprimirPilha() {
        System.out.print("Pilha (topo → base): ");
        No atual = topo;
        while (atual != null) {
            System.out.print(atual.valor + (atual.abaixo != null ? " → " : ""));
            atual = atual.abaixo;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        empilhar(10);
        empilhar(25);
        empilhar(40);
        empilhar(55);

        imprimirPilha();
        System.out.println("Topo atual: " + mostrarTopo()); // 55

        desempilhar();
        System.out.println("Após desempilhar 55:");
        imprimirPilha();
        System.out.println("Topo atual: " + mostrarTopo()); // 40
    }
}
