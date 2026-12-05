import java.util.Scanner;
 public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the character:");
        char a = sc.next().charAt(0);
        int b=(int)a;
        System.out.println("The ASCII value is :");
        System.out.print(b);
       
    }
}
