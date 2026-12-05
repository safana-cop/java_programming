import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("a:");
    int a=sc.nextInt();
    if(a>0 && a<=9)
    System.out.println("Single digit");
    else if(a>=10 && a<=99)
    System.out.println("Two digit");
    else if(a>=100 && a<=999)
    System.out.println("Three digit");
    else
     System.out.println("Invalid");    
    
    }
}11
