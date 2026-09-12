import java.util.Scanner;
public class max {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        int max = A;
        int small =A;
        if (B > max) {
            max = B;
        }
        if (C > max) {
            max = C;
        }
        if (B< small) {
            small = B;
        }
        if (C < small) {
            small = C;
        }
        System.out.print(small + " " + max);
    }

}
