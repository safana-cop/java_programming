import java.util.Scanner;
 public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Date:");
        int d= sc.nextInt();
        System.out.println("Enter the Month:");
        int m= sc.nextInt();
        System.out.println("Enter the year:");
        int y= sc.nextInt();
        System.out.printf("%02d/%02d/%04d",d,m,y);
      
    }
}
