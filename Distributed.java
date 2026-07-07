import java.util.Scanner;

public class Distributed {

    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int gcd = gcd(a, b);
        long lcm = (long) a * b / gcd;

        System.out.println("Greatest Synchronization Unit:" + gcd);
        System.out.println("Unified Execution Cycle:" + lcm);

        sc.close();
    }
}