import java.util.Scanner;
 public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the character:");
        char a = sc.next().charAt(0);
        System.out.print("The character in single quotes:");
        System.out.printf("'%s'",a);
       
    }
}
