import java.util.Scanner;

public class Circle {
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        double PI = 3.141592653;
        double R = sc.nextDouble();
        double Area = PI * R*R;

        System.out.println( Area);
    }
}
    