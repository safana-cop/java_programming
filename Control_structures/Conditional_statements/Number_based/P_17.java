import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("a:");
    int a=sc.nextInt();
    System.out.println("b:");
    int b=sc.nextInt();
    int n1=a%10;
    int n2=b%10;
    if(n1==n2)
    System.out.println("Same last digit");
    else
    System.out.println("different last digits");
    
    }
}
