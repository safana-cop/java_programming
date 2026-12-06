import java.util.*;
class Main {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
        System.out.println("Age:");
        int Age=sc.nextInt();

        if(Age>=18){
                  System.out.println("Voter Id(true/false):");
        boolean voterid=sc.nextBoolean();
            if(voterid)
           System.out.println("eligible to vote");
                
            else
                System.out.println("VoterID is required");}
        else
            System.out.println(" NOT eligible to vote");
        
        
    }
}  
