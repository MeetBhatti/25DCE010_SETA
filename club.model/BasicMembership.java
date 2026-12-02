import club.model.Fitzone;
public class BasicMembership extends Membership {
     
    BasicMembership(String name, int Months)
    {
        super(name,Months);
    }
    BasicMembership(String name)
    {
        super(name,1);
    }

     @Override
      String type()
     {
        return "BASIC";
     }

      @Override
     int MonthlyFee(){
        return 1000;
     }

      @Override
      int totalFee(){
        return 1000 * super.months;
     }

      @Override
      public String receipt(){
        StringBuilder sb = new StringBuilder();
        sb.append(super.id);
        sb.append(" ");
        sb.append(super.name);
        sb.append(" ");
        sb.append( type());
        sb.append(" ");
        sb.append(super.months);
        sb.append(" ");
        sb.append(String.format("%.02d", totalFee()));
        
        return sb;
     }

      @Override
    public static int getCreated(){
        return  counter;
    }

    
}
