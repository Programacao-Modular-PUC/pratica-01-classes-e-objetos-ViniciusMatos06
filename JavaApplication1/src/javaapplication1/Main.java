
package javaapplication1;

import Exercicio2.Pessoa;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);
        Pessoa pessoa1 = new Pessoa();

        System.out.println("Digite seu nome");
        pessoa1.setNome(leitura.nextLine());
        System.out.println("Digite seu sobrenome");
       pessoa1.setSobrenome(leitura.nextLine());
        System.out.print("Digite a idade: ");
        pessoa1.setIdade(leitura.nextInt());
        System.out.println("Seu peso: ");
        pessoa1.setPeso(leitura.nextDouble());
        System.out.println("Sua altura:  ");
        pessoa1.setAltura(leitura.nextDouble());

        pessoa1.CalculaIMC();
        pessoa1.MostraIMC();
        pessoa1.informaObesidade();

    }
    
}
