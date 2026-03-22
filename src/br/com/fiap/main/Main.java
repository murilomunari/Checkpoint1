// Murilo Munari Bissiato RM569602

package br.com.fiap.main;

import br.com.fiap.bean.DespesaFamiliar;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DespesaFamiliar despesaFamiliar = new DespesaFamiliar();
        Scanner scanner;

        try {
            scanner = new Scanner(System.in);

            System.out.println("Informe a renda familiar: ");
            despesaFamiliar.rendaFamiliar = scanner.nextDouble();

            System.out.println("Qual é o número de moradores: ");
            despesaFamiliar.numeroDeMoradores = scanner.nextInt();

            System.out.println("Informe o valor da conta de luz: ");
            despesaFamiliar.gastoComLuz = scanner.nextDouble();

            System.out.println("Informe o valor da conta de água: ");
            despesaFamiliar.gastoComAgua = scanner.nextDouble();

            System.out.println("Informe o valor da conta da internet: ");
            despesaFamiliar.gastoComInternet = scanner.nextDouble();

            System.out.println("Informe o valor da mensalidade da academia: ");
            despesaFamiliar.valorMensalidadeDaAcademia = scanner.nextDouble();

            System.out.printf(
                    "Renda Familiar: R$ %.3f\nTotal de Despesas: R$ %.3f\nRenda Familiar Líquida: R$ %.3f",
                    despesaFamiliar.rendaFamiliar,
                    despesaFamiliar.calcularTotalDeDespesas(),
                    despesaFamiliar.calcularRendaFamiliarLiquida()
            );

        } catch (Exception e) {
            System.out.println("Valor informado errado!");
        }
    }
}
