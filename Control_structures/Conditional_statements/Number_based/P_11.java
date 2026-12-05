import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("n:");
    int n=sc.nextInt();
    int a=n/100;
    if(a%2==0)
    System.out.println("Even");
    else
     System.out.println("Odd");
        }
}
