import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Funcionario> folha = List.of(
                new Gerente("Ana", 8000.00, 400.00),
                new Estagiario("Emanuel", 67.00, 1089),
                new Desenvolvedor("Ricardo", 500.00, 8, 40));

        System.out.println("Folha de pagamento:");
        double totalFolha = 0;
        for (Funcionario funcionario : folha) {
            /* Polimorfismo: a mesma chamada executa a regra correta conforme o
               objeto seja Gerente, Estagiario ou Desenvolvedor. */
            double remuneracao = funcionario.CalcularRemuneracao();
            totalFolha += remuneracao;
            System.out.printf("%s: R$ %.2f%n", funcionario.getNome(), remuneracao);
        }
        System.out.printf("Total da folha: R$ %.2f%n", totalFolha);

    }

    /* Main depende apenas de Funcionario, não dos tipos concretos. Uma nova
       subclasse só sobrescreve CalcularRemuneracao; não exige if/else nem
       mudança no processamento da folha, reduzindo o acoplamento. */
}
