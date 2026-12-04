import java.util.*;
class Main {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter grade:");
    int a=sc.nextInt();
    System.out.println((a<0 || a>100)?"INVALID MARK":(a>35)?"PASS":"FAIL");
    }
}
