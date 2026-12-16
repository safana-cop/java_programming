import java.util.Scanner;
public class Main {
    static void vowelConsonent(String s){
       
        int vcount=0;
        int ccount=0;
       
        for(int i=0;i<s.length();i++){
    char ch=s.toLowerCase().charAt(i);
            if(ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u')
                vcount++;
            
            else
                ccount++;
            }
        System.out.println(vcount);
                System.out.println(ccount);

    
        }
public static void main(String[] args){
     Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    vowelConsonent(s);
    
    
}
        
    }
