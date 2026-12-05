import java.util.*;
class Main {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter n:");
    int n=sc.nextInt();
    System.out.println(n>0 && (n&(n-1))==0? "It is a power of 2":"Not a power of 2");
    }
}
