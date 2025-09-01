import java.util.Scanner;

public class atividade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declarando as variáveis para as notas
        double N1, N2, N3, N4, N5, N6, N7, N8;
        double B1, B2, B3, B4, S1, S2, M1;

        // Entrada das notas
        System.out.println("Digite a primeira nota:");
        N1 = input.nextDouble();
        System.out.println("Digite a segunda nota:");
        N2 = input.nextDouble();
        System.out.println("Digite a terceira nota:");
        N3 = input.nextDouble();
        System.out.println("Digite a quarta nota:");
        N4 = input.nextDouble();
        System.out.println("Digite a quinta nota:");
        N5 = input.nextDouble();
        System.out.println("Digite a sexta nota:");
        N6 = input.nextDouble();
        System.out.println("Digite a sétima nota:");
        N7 = input.nextDouble();
        System.out.println("Digite a oitava nota:");
        N8 = input.nextDouble();

        // Cálculo das médias dos bimestres
        B1 = (N1 + N2) / 2;
        B2 = (N3 + N4) / 2;
        B3 = (N5 + N6) / 2;
        B4 = (N7 + N8) / 2;

        // Cálculo das médias dos semestres
        S1 = (N1 + N2 + N3 + N4) / 4;
        S2 = (N5 + N6 + N7 + N8) / 4;

        // Cálculo da média final
        M1 = (B1 + B2 + B3 + B4) / 4;

        // Saída dos resultados
        System.out.println("A média do 1º bimestre é: " + B1);
        System.out.println("A média do 2º bimestre é: " + B2);
        System.out.println("A média do 3º bimestre é: " + B3);
        System.out.println("A média do 4º bimestre é: " + B4);
        System.out.println("A média do 1º semestre é: " + S1);
        System.out.println("A média do 2º semestre é: " + S2);
        System.out.println("A média final é: " + M1);

    }
}
