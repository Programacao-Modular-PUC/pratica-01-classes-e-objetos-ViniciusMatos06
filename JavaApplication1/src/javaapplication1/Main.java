
package javaapplication1;

import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
            Scanner leitura = new Scanner(System.in);
            Triangulo t1 = new Triangulo();
            double valorC1,valorC2;
            
       System.out.println("Digite o valor do cateto 1");
       valorC1 = leitura.nextDouble();
       t1.setC1(valorC1);
       System.out.println("Agora, digite o valor do cateto 2");
       valorC2 = leitura.nextDouble();
       t1.setC2(valorC2);
      
       System.out.println("Hipotenusa = "+ t1.CalculaHipotenusa());
       
       System.out.println("Digite o valor da altura");
       double altura = leitura.nextDouble();
       t1.setA(altura);
       System.out.println("Digite o valor da altura");
       double base = leitura.nextDouble();
       t1.setB(base);
      System.out.println("Area = "+ t1.CalculaArea());
       
       
       
       
       
       
        
    }
    
}
