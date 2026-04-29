// Questão 19 - Converter número decimal em qualquer base (2–8) usando pilha

import java.util.Scanner;

public class Q19_ConversorBase {

    // Pilha estática simples de inteiros
    static int[] pilha = new int[64];
    static int topo = -1;

    static void push(int valor) {
        pilha[++topo] = valor;
    }

    static int pop() {
        if (topo < 0) throw new RuntimeException("Pilha vazia!");
        return pilha[topo--];
    }

    static boolean vazia() {
        return topo < 0;
    }

    // Questão 19: converte decimal para a base informada usando pilha
    static String converterBase(int numero, int base) {
        if (base < 2 || base > 8) throw new IllegalArgumentException("Base deve ser entre 2 e 8.");
        if (numero == 0) return "0";

        boolean negativo = numero < 0;
        numero = Math.abs(numero);

        while (numero > 0) {
            push(numero % base);
            numero /= base;
        }

        StringBuilder resultado = new StringBuilder();
        if (negativo) resultado.append('-');
        while (!vazia()) {
            resultado.append(pop());
        }
        return resultado.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número decimal: ");
        int numero = sc.nextInt();

        System.out.print("Digite a base (2 a 8): ");
        int base = sc.nextInt();

        String resultado = converterBase(numero, base);
        System.out.println(numero + " em base " + base + " = " + resultado);

        // Exemplos de demonstração
        System.out.println("\n--- Exemplos ---");
        System.out.println("10 em base 2  = " + converterBase(10, 2));   // 1010
        System.out.println("255 em base 8 = " + converterBase(255, 8));  // 377
        System.out.println("42 em base 3  = " + converterBase(42, 3));   // 1120
        System.out.println("64 em base 4  = " + converterBase(64, 4));   // 1000
    }
}
