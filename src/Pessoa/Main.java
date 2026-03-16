package Pessoa;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Sobrenome: ");
        String sobrenome = sc.nextLine();

        System.out.print("Idade: ");
        int idade = sc.nextInt();

        System.out.print("Altura (ex: 1.75): ");
        double altura = sc.nextDouble();

        System.out.print("Peso: ");
        double peso = sc.nextDouble();

        Pessoa pessoa = new Pessoa(nome, sobrenome, idade, altura, peso);

        double imc = pessoa.calculaIMC();

        System.out.println("\nPessoa: " + pessoa.getNome() + " " + pessoa.getSobrenome());
        System.out.println("IMC: " + imc);
        System.out.println("Classificacao: " + pessoa.informaObesidade());
    }
}