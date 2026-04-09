/*
Faça um programa em Java que receba:

    um número inteiro,
    um número de ponto flutuante e
    uma palavra (String).

Na sequência, imprima os valores lidos na saída padrão, um valor por linha.

Dicas:
 - Usar Scanner para ler da entrada padrão.
 - Usar System.out.println() para imprimir na saída padrão.
 */


import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args){
        int num_inteiro;
        float num_flutuante;
        String palavra;

        Scanner entrada = new Scanner(System.in);
        num_inteiro = entrada.nextInt();
        num_flutuante = entrada.nextFloat();
        palavra = entrada.next();


        System.out.println(num_flutuante);
        System.out.println(palavra);
        System.out.println(num_inteiro);
    }
}
