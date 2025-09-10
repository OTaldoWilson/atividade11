package com.mycompany.atividade11;
import java.util.ArrayList;
import java.util.Scanner;

public class Atividade11 {

    public static void main(String[] args) {
        
        MostrarFrutas();
        System.out.println("#####################################################");
        ApresentarInteiros();
    }
    
    static void  MostrarFrutas()
    {
        ArrayList<String> frutas = new ArrayList<>();
        
        System.out.println("#####################################################");
        
        System.out.println("Frutas cadastradas:");
        for (String fruta : frutas)
        {
            System.out.println("Produto: " + fruta);
        }
        
        System.out.println("#####################################################");
        
        frutas.add("Maca");
        frutas.add("Morango");
        frutas.add("Abacaxi");
        frutas.add("Mamão");
        frutas.add("Laranja");
        
        System.out.println("Frutas cadastradas:");
        for (String fruta : frutas)
        {
            System.out.println("Produto: " + fruta);
        }
        
        frutas.add("Pessego");
        frutas.add("Banana");
        frutas.add("Uva");
        
        System.out.println("#####################################################");
        
        System.out.println("Frutas cadastradas:");
        for (String fruta : frutas)
        {
            System.out.println("Produto: " + fruta);
        }
        
        frutas.remove(1);
        
        System.out.println("#####################################################");
        
        System.out.println("Frutas cadastradas:");
        for (String fruta : frutas)
        {
            System.out.println("Produto: " + fruta);
        }
    }
    
    static void ApresentarInteiros()
    {
        ArrayList<Integer> inteiros = new ArrayList<>();
        Scanner scan = new Scanner(System.in);
        
        int soma=0;
        double media;
        int maior=0;
        
        for (int i=0;i<5;i++)
        {
            System.out.println("Digite um numero inteiro: ");
            inteiros.add(i,scan.nextInt());
        }
        
        for (int i : inteiros)
        {
            soma += i;
            if (i > maior)
                maior=i;
        }
        
        media = soma / inteiros.size();
        
        System.out.println("A soma dos valores e: " + soma);
        System.out.println("A media dos valores e: " + media);
        System.out.println("O maior valor e: " + maior);
        
    }
    
}
