import java.util.*;
class Main {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a:");
    int a=sc.nextInt();
    int b=a%10;
    System.out.println("The last digit is:" +b);
    int c=a/100;
    System.out.println("The first digit is:" +c);
    System.out.println("The sum of the first and last digit of a 3-digit number is:" +(b+c));
    }
}
