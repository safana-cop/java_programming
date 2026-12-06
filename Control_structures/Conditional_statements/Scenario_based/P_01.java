import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
        System.out.println("Bill:");
        double bill=sc.nextDouble();
        double discount=0;
        if(bill<100)
           System.out.println("NO discount");
        if(bill>=100 && bill<500)
        discount=10;
        if(bill>=500 && bill<1000)
         discount=30;
        if(bill>=1000 && bill<2000)
         discount=50;

        discount=bill*discount/100;
        double Amount=bill-discount;

        System.out.println("discount:"+discount +"%");
        System.out.println("double discount:"+discount);
         System.out.println("Final Bill:"+Amount);
        
    }
}
