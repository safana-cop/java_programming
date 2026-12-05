import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("a:");
    char ch=sc.next().charAt(0);
    System.out.println(ch);
    int b=(int)ch;
    System.out.println("The value is:"+b);
    if(b%2==0)
    System.out.println("Even");
    else 
    System.out.println("Odd");
    
    }
}
