package club.app;
import club.model;
import java.Exception.*;
import java.RuntimeExcetion.*;
public class Main {
    public static void main(String[] args)
    {   
        // Crete Objects or assign references to Membership abstact class

        try{
             Membership[]  membership = {
            new BasicMembership("Asha",3);
            new BasicMembership("Ravi",1);
            new PremiumMembership("Meera",6);
            new PremiumMembership("Karan",12);
        }

        for(Membership m: membership)
        {
            System.out.println("Created: " + m.receipt());
        }

        }
        catch(InvalidDurationException e)
        {
            System.out.println("Rejected: " + e.getmessage());
        }
         catch(FreezeLimitException e)
        {
            System.out.println("Rejected: " + e.getmessage());
        }


        //Meera 
        try{
            membership[2].freeze(20);
        }
         catch(FreezeLimitException e)
         {
            System.out.println(e.getmessage());
         }

         //Karan 
        try{
            membership[3].freeze(30);
        }
         catch(FreezeLimitException e)
         {
            System.out.println(e.getmessage());
         }

         // Asha 
        try{
            membership[0].freeze(20);
        }
         catch(FreezeLimitException e)
         {
            System.out.println(e.getmessage());
         }
         
         //Membership
         System.out.println("Membership Create: "+ Membership.getCreated());

        
        



       
    }
}
