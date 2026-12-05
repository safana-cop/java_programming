import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("a:");
    int a=sc.nextInt();
    int n=a%10;
    if(n%3==0)
    System.out.println("The last digit is divisible by 3");
    else
     System.out.println("The last digit is not divisible by 3");
        }
}
