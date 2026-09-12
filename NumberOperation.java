import java.util.Scanner;
public class NumberOperation{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double X = sc.nextDouble();
        double Y = sc.nextDouble();
        double result = X/Y;
        System.out.println("floor " + (long)X + " / " + (long)Y + " = " + (long)Math.floor(result));
        System.out.println("ceil " + (long)X + " / " + (long)Y + " = " + (long)Math.ceil(result));
        System.out.println("round " + (long)X + " / " + (long)Y + " = " + (long)Math.round(result));
    }
}
