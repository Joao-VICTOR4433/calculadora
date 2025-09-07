package org.example;
import java.util.Scanner;
public class casepart2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Continuar s/n?");
        String continuar = leitor.next();
        while (continuar.equals("s")){
            System.out.println("Escolha a sua opção:" +
                    "\n1-soma" +
                    "\n2-subtração" +
                    "\n3-Multiplicação" +
                    "\n4-Divisão" +
                    "\n5-Potência" +
                    "\n6-Sair");
            int numero = leitor.nextInt();
            if (numero==6){
                System.out.println("Você saiu");
                break;
            }
            System.out.println("Digite o valor do primeiro número: ");
            double valor1 = leitor.nextDouble();
            System.out.println("Digite o valor do segundo número: ");
            double valor2 = leitor.nextDouble();
            double resultado=0;
            switch (numero) {
                case 1:
                    resultado = valor1 + valor2;
                    System.out.println("O valor da soma é " + resultado);
                    break;
                case 2:
                    resultado = valor1 - valor2;
                    System.out.println("O valor da subtração " + resultado);
                    break;
                case 3:
                    resultado = valor1 * valor2;
                    System.out.println("O valor da multiplicação  " + resultado);
                    break;
                case 4:
                    resultado = valor1 / valor2;
                    System.out.println("O valor da divisão " + resultado);
                    break;
                case 5:
                    resultado = Math.pow(valor1, valor2);
                    System.out.println("O resultado da potencia  " + resultado);
                    break;
                default:
                    System.out.println("Escolha invalida");
            }
            System.out.println("Continuar s/n?");
            continuar = leitor.next();
            }
        System.out.println("ENCERRADO!");
        leitor.close();
        }
    }
