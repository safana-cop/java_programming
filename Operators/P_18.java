import java.util.*;
class Main {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter n:");
    int n=sc.nextInt();
    System.out.println(n>0?"Positive":(n<0?"Negative":"Zero"));
    }
}
