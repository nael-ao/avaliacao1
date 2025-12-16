package mentoriaTech;

import java.util.Locale;
import java.util.Scanner;

public class Prova01_ativ01 {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double[] n = new double[8];

        System.out.println("Digite as 8 notas anuais (em ordem):");
        for (int i = 0; i < 8; i++) {
            System.out.printf("Nota %d: ", i + 1);
            n[i] = sc.nextDouble();
        }

        // Médias bimestrais (cada bimestre = média de 2 notas)
        double b1 = (n[0] + n[1]) / 2.0;
        double b2 = (n[2] + n[3]) / 2.0;
        double b3 = (n[4] + n[5]) / 2.0;
        double b4 = (n[6] + n[7]) / 2.0;

        // Médias semestrais
        double s1 = (b1 + b2) / 2.0;
        double s2 = (b3 + b4) / 2.0;

        // Média final
        double mediaFinal = (s1 + s2) / 2.0;

        // Saída formatada (igual ao exemplo)
        System.out.println();
        System.out.printf("1º Bimestre: %.1f%n", b1);
        System.out.printf("2º Bimestre: %.1f%n", b2);
        System.out.printf("1º Semestre: %.1f%n", s1);

        System.out.println();

        System.out.printf("3º Bimestre: %.1f%n", b3);
        System.out.printf("4º Bimestre: %.1f%n", b4);
        System.out.printf("2º Semestre: %.1f%n", s2);

        System.out.println("--------------------");
        System.out.printf("Média Final: %.1f%n", mediaFinal);

        sc.close();
    }
}
