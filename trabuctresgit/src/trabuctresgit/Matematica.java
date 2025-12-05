package trabuctresgit;


import java.util.Scanner;

public class Matematica {
    
    public Integer soma(Integer num1, Integer num2) {
        return num1 + num2;
    }
    
    public static void main(String[] args) {
        Integer somaInt;

        Scanner scanner = new Scanner(System.in);

        // Solicita o primeiro número
        System.out.print("Digite o primeiro número inteiro: ");
        Integer n1 = scanner.nextInt();

        // Solicita o segundo número
        System.out.print("Digite o segundo número inteiro: ");
        Integer n2 = scanner.nextInt();

        // Cria uma instância de Matematica
        Matematica m = new Matematica();

        // Chama o método soma usando a instância
        somaInt = m.soma(n1, n2);

        // Exibe o resultado
        System.out.println("A soma dos dois números é: " + somaInt);

        scanner.close();
    }
}
