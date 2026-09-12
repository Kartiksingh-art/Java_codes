import java.util.Scanner;
public class Simple{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        Long X = sc.nextLong();
        Long Y = sc.nextLong();
        System.out.println(X +" + " + Y + " = " + (X+Y));
        System.out.println(X +" * " + Y + " = " + (X*Y));
        System.out.println(X +" - " + Y + " = " + (X-Y));
    }
}

