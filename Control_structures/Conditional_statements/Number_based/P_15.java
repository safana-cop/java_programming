import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("n:");
    int n=sc.nextInt();
    if(n%3==0 || n%7==0)
    System.out.println("It is divisble by both 5 and 7");
    else
    System.out.println("It is not divisble by both 5 and 7");
    
    }
}
