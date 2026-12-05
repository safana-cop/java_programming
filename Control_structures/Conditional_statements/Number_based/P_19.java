import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("a:");
    int a=sc.nextInt();
    System.out.println("b:");
    int b=sc.nextInt();
    int n=a*b;
    if(n>0)
    System.out.println("Positive");
    else if(n<0)
     System.out.println("Negative"); 
    else
      System.out.println("Zero");
    
    }
}-
