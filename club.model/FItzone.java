package club.model;

abstract class Membership{
     final String id;
   final String name;
    int months;
   public  static int counter=0;

     Membership(String name,int months)
     {
        this.name = name;
        this.months = months;
        this.id = generateId();

     }
     Membership(String name)     
     {
        this(name, 1);
     }
     public String generateId()
     {
        if(monthsChecked())
        {
            String tempId = toString(counter);
            String tempString = String.format("%.03d", counter);
            return "FC" + tempid;
        }
     }

    public boolean monthsChecked() throws InvalidDurationException
    {
        if(months>=1 && months<=24){
           counter++;
           return true;
        }
        else{
            throw new InvalidDurationException("Invalid Duration: " + months);
        }
     }

     public String getId()
     {
        return id;
     }
     public String getName()
     {
        return name;
     }

     abstract String type();
     abstract int MonthlyFee();
     abstract int totalFee();
     abstract String receipt();
      abstract static int getCreated();

}

public class Fitzone{
   public static void main(String[] args)
   {

   }

}