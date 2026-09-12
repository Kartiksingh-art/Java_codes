import java.util.Scanner;
public class brother{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String S1 = sc.next();
        String A1 = sc.nextLine();
        String S2 = sc.next();
        String A2 = sc.nextLine();
        
        if (A1.equals(A2)){
            System.out.println("ARE Brothers");
        }
        else{
            System.out.println("NOT");
        }
    }
}
