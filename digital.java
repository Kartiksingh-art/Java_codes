import java.util.Scanner;
public class digital{
    public static void main(String[]args){
       Scanner sc = new Scanner(System.in);
        long N = sc.nextLong();
        long M = sc.nextLong();
        long answer = (N%10) + (M%10);
        System.out.println(answer);
    }
}
