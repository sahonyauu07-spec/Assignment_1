public class Task1 {

    public static int sumDigitsRec(int n, int[] calls) {
        calls[0]++;
        n = Math.abs(n);
        if (n < 10) {
            return n;
        }
        return (n % 10) + sumDigitsRec(n / 10, calls);
    }

    public static void main(String[] args) {
        int x = 12345; // подставьте свой x
        int[] calls = new int[1];

        int result = sumDigitsRec(x, calls);
        System.out.println("result = " + result + ", calls = " + calls[0]);
    }
}
