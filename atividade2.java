import java.util.Scanner;

public class SistemaEscolarSimples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double n1, n2, n3, n4, n5, n6, n7, n8;
        double media1, media2, media3, media4;
        double semestre1, semestre2, mediaFinal;

        System.out.println("Digite as 8 notas do aluno:");

        System.out.print("Nota 1: ");
        n1 = sc.nextDouble();

        System.out.print("Nota 2: ");
        n2 = sc.nextDouble();

        System.out.print("Nota 3: ");
        n3 = sc.nextDouble();

        System.out.print("Nota 4: ");
        n4 = sc.nextDouble();

        System.out.print("Nota 5: ");
        n5 = sc.nextDouble();

        System.out.print("Nota 6: ");
        n6 = sc.nextDouble();

        System.out.print("Nota 7: ");
        n7 = sc.nextDouble();

        System.out.print("Nota 8: ");
        n8 = sc.nextDouble();

        // médias bimestrais
        media1 = (n1 + n2) / 2;
        media2 = (n3 + n4) / 2;
        media3 = (n5 + n6) / 2;
        media4 = (n7 + n8) / 2;

        // médias semestrais
        semestre1 = (media1 + media2) / 2;
        semestre2 = (media3 + media4) / 2;

        // média final
        mediaFinal = (semestre1 + semestre2) / 2;

        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Média do 1° bimestre: " + media1);
        System.out.println("Média do 2° bimestre: " + media2);
        System.out.println("Média do 3° bimestre: " + media3);
        System.out.println("Média do 4° bimestre: " + media4);

        System.out.println("\nMédia do 1° semestre: " + semestre1);
        System.out.println("Média do 2° semestre: " + semestre2);

        System.out.println("\nMÉDIA FINAL: " + mediaFinal);

        sc.close();
    }
}
	