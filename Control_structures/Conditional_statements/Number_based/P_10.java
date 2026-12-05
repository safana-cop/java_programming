import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("n1:");
    int n1=sc.nextInt();
    System.out.println("n2:");
    int n2=sc.nextInt();
    int n=n1+n2;
    if(n%2==0)
    System.out.println("Even");
    else
     System.out.println("Odd");
        }
}
