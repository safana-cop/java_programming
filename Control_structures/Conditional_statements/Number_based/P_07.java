import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("a:");
    int a=sc.nextInt();
    System.out.println("b:");
    int b=sc.nextInt();
    System.out.println("c:");
    int c=sc.nextInt();
    if(a<b)
    System.out.println("a is smaller");
    else if(b<c)
    System.out.println("b is smaller");
    else
    System.out.println("c is smaller");
        }
}
