import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

        System.out.println("Informe o valor da hora-aula: ");
double valorhoraaula = sc.nextDouble();
        System.out.println("Informe o número de horas trabalhadas: ");
double horastrabalhadas = sc.nextDouble();
        System.out.println("Informe a porcentagem de desconto do INSS: ");
double porcentagem = sc.nextDouble();


//a
double salariobruto = valorhoraaula * horastrabalhadas;
        System.out.println("Valor do salário bruto: " + salariobruto);

        //b
        double descontoinss = salariobruto * (porcentagem / 100.0);
        System.out.println("Valor descontado do salário bruto: " + descontoinss);

        //c
        double salarioliquido = salariobruto - descontoinss;
        System.out.println("Valor do salário líquido: " + salarioliquido);

        //d
        System.out.println("Valor do salário líquido com duas casas decimais: " + salarioliquido);
    }
}
