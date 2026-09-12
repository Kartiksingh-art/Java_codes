import java.util.Scanner;
public class CapitalorSmallorDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        if (ch>='A' && ch<='Z') {
            System.out.println("ALPHA"+ "\n" + "IS CAPITAL");
        }  if (ch>='a' && ch<='z') {
            System.out.println("ALPHA"+ "\n" + "IS SMALL");
        }if(ch>='0' && ch<='9') {
            System.out.println( "IS DIGIT");
        }
    }
}
