import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the temperature in Celsius:");
    int C =sc.nextInt();
    double F=(C*9.0/5)+32;
        System.out.println("The temperature in Fahrenheit is:"+F);
    }
}
