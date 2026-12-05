import java.util.Scanner;
 public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first word:");
        String a = sc.next();
        System.out.println("Enter the second word:");
        String b = sc.next();
        System.out.print("The words in the double quotes are:");
        System.out.printf("\"%s\" \"%s\"",a,b);
       
    }
}
