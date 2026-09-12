import java.util.Scanner;
public class Charg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        if (ch>='A' && ch<='Z'){
                System.out.print(Character.toLowerCase(ch));
        }if (ch>='a' && ch<='z'){
            System.out.print(Character.toUpperCase(ch));
        }
    }
}

