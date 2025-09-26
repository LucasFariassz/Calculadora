import java.util.Scanner;
public class Main {
    public static void main (String[] args) {

        double result;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Seja muito bem vindo á calculadora virtual!!");
        System.out.println("Digite um numero:\n");
        int num1 = scanner.nextInt();

        System.out.println("\nDigite outro numero:\n");
        int num2 = scanner.nextInt();
        int choice;

        do {
            System.out.println("---------Menu----------" +
                    "\n1.ADICAO" + "\n2.SUBTRAÇÃO" + "\n3.MULTIPLICACAO" + "\n4.DIVISAO" + "\n5.SAIR" +
                    "\n------------------\n");
            System.out.println("Digite um numero entre 1 e 5");
            choice = scanner.nextInt();

            if (choice < 1 || choice > 5) {
                System.out.println("Digite um numero valido!");
            }
        } while (choice < 1 || choice > 5);

        switch (choice) {
            case 1:
                result = num1 + num2;
                System.out.println("O resultado da Adição é: " + result);
                break;

            case 2:
                result = num1 - num2;
                System.out.println("O resultado da Subtração é: " + result);
                break;

            case 3:
                result = num1 * num2;
                System.out.println("O resutaldo da Multiplicação é: " + result);
                break;

            case 4:
                result = (double) num1 / num2;
                System.out.println("O resultado da Divisão é: " + result);
                break;

            default:
                System.out.println("Saindo do sistema!");
                break;
        }
    }

}
