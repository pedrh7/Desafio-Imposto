package imposto;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double salarioAnual, rendaServicoAnual, rendaGanhoCapitalAnual;
        double gastosMedicos, gastosEducacionais;
        double salarioMensal, impostoSalario, impostoServico, impostoGanhoCapital;
        double impostoBrutoTotal, maxDedutivel, gastosDedutiveis, abatimento, impostoDevido;

        System.out.print("Informe a renda anual com salário: ");
        salarioAnual = sc.nextDouble();

        System.out.print("Informe a renda anual com prestação de serviço: ");
        rendaServicoAnual = sc.nextDouble();

        System.out.print("Informe a renda anual com ganho de capital: ");
        rendaGanhoCapitalAnual = sc.nextDouble();

        System.out.print("Informe os gastos médicos: ");
        gastosMedicos = sc.nextDouble();

        System.out.print("Informe os gastos educacionais: ");
        gastosEducacionais = sc.nextDouble();

        salarioMensal = salarioAnual / 12.0;

        if (salarioMensal < 3000.0) {
            impostoSalario = 0.0;
        } else if (salarioMensal < 5000.0) {
            impostoSalario = salarioAnual * 0.10;
        } else {
            impostoSalario = salarioAnual * 0.20;
        }

        impostoServico = rendaServicoAnual * 0.15;
        impostoGanhoCapital = rendaGanhoCapitalAnual * 0.20;

        impostoBrutoTotal = impostoSalario + impostoServico + impostoGanhoCapital;
        maxDedutivel = impostoBrutoTotal * 0.30;

        gastosDedutiveis = gastosMedicos + gastosEducacionais;

        if (gastosDedutiveis > maxDedutivel) {
            abatimento = maxDedutivel;
        } else {
            abatimento = gastosDedutiveis;
        }

        impostoDevido = impostoBrutoTotal - abatimento;

        System.out.println();
        System.out.println("RELATÓRIO DE IMPOSTO DE RENDA");
        System.out.println();
        System.out.println("CONSOLIDADO DE RENDA:");
        System.out.printf("Imposto sobre salário: %.2f%n", impostoSalario);
        System.out.printf("Imposto sobre serviços: %.2f%n", impostoServico);
        System.out.printf("Imposto sobre ganho de capital: %.2f%n", impostoGanhoCapital);
        System.out.println();
        System.out.println("DEDUÇÕES:");
        System.out.printf("Máximo dedutível: %.2f%n", maxDedutivel);
        System.out.printf("Gastos dedutíveis: %.2f%n", gastosDedutiveis);
        System.out.println();
        System.out.println("RESUMO:");
        System.out.printf("Imposto bruto total: %.2f%n", impostoBrutoTotal);
        System.out.printf("Abatimento: %.2f%n", abatimento);
        System.out.printf("Imposto devido: %.2f%n", impostoDevido);

        sc.close();
    }
}