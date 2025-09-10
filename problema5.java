import java.util.Arrays;
import java.util.Scanner;

public class problema5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome " + (i + 1) + ": ");
            nomes[i] = sc.nextLine();
        }

        Arrays.sort(nomes);

        System.out.println("Nomes em ordem alfabetica:");
        for (String nome : nomes) {
            System.out.println(nome);
        }

        sc.close();
    }
}
