import java.util.Scanner;
 public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the octal value:");
        String str = sc.next();
        int b= Integer.parseInt(str,8);
        System.out.println("The number:");
        System.out.print(b);
       
    }
}
