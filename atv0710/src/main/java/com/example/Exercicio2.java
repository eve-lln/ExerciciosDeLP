package com.example;

import java.util.Scanner;

public class Exercicio2 {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double nota;

        System.out.println("Digite a nota do aluno: ");
        nota = ler.nextDouble();

        if(nota <4){
            System.out.println("Insuficiente");
        }

        else if(nota >=4 && nota <=6.9){
            System.out.println("Regular");
        } 

        else if(nota >=7 && nota <=8.9){
            System.out.println("Bom");
        }

        else if(nota >=9 && nota <=10){
            System.out.println("Excelente");
        }

        else{
            System.out.println("Inválido");
        }
    }
}
