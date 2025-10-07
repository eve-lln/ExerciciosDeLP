package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int numero1, numero2;

        System.out.println("Digite o primeiro número: ");
        numero1 = ler.nextInt();

        System.out.println("Digite o segundo número: ");
        numero2 = ler.nextInt();

        if (numero1 > numero2) {
            System.out.println("O primeiro número é maior que o segundo.");

        } else if (numero2 > numero1) {
            System.out.println("O segundo número é maior que o primeiro.");

        } else {
            System.out.println("Os números são iguais.");
        }

    }
}