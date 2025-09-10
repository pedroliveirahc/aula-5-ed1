import java.util.Scanner;

public class problema1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            System.out.print("Digite numero: ");
            int num = sc.nextInt();
            System.out.println("Dobro: " + dobro(num));
        }

        sc.close();
    }

    public static int dobro(int n) {
        return n * 2;
    }
}
