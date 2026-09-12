import java.util.Scanner;
public class Summation{
    public static void main(String[]args){
       Scanner sc = new Scanner(System.in);
        long N = sc.nextLong();
        long answer = (N *(N + 1))/ 2;
        System.out.println(answer);
    }
}
