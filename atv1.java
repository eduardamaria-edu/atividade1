import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];

        // Entrada das notas
        for(int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do bimestre " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Cálculo das médias bimestrais
        double mediaBimestre1 = (notas[0] + notas[1]) / 2;
        double mediaBimestre2 = (notas[2] + notas[3]) / 2;
        double mediaBimestre3 = (notas[4] + notas[5]) / 2;
        double mediaBimestre4 = (notas[6] + notas[7]) / 2;

        // Cálculo das médias semestrais
        double mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2;
        double mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2;

        // Cálculo da média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Exibir resultados
        System.out.println("\nMédias Bimestrais:");
        System.out.println("Bimestre 1: " + mediaBimestre1);
        System.out.println("Bimestre 2: " + mediaBimestre2);
        System.out.println("Bimestre 3: " + mediaBimestre3);
        System.out.println("Bimestre 4: " + mediaBimestre4);

        System.out.println("\nMédias Semestrais:");
        System.out.println("Semestre 1: " + mediaSemestre1);
        System.out.println("Semestre 2: " + mediaSemestre2);

        System.out.println("\nMédia Final: " + mediaFinal);

        scanner.close();
    }
}