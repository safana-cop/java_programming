import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the temperature in Fahrenheit:");
    int F =sc.nextInt();
    double C=(F-32)*5.0/9;
        System.out.println("The temperature in celsius is:"+C);
    }
}
