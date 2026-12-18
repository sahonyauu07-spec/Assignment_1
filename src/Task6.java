import java.util.Scanner;

public class Task6 {
    static int calls = 0;
    static int moves = 0;

    static void hanoi(int n, char A, char B, char C) {
        calls++;

        if (n == 0) {
            return;
        }

        hanoi(n - 1, A, C, B);

        System.out.println("Disk " + n + ": " + A + " -> " + C);
        moves++;

        hanoi(n - 1, B, A, C);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Number must be non-negative");
            return;
        }

        hanoi(n, 'A', 'B', 'C');

        System.out.println("Moves = " + moves);
        System.out.println("Calls = " + calls);
    }
}

