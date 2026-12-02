import club.model.Fitzone;
public class PremiumMembership extends Membership implements Freezable{
    PremiumMembership(String name, int Months)
    {
        super(name,Months);
    }
    @Override
      String type()
     {
        return "PREMIUM";
     }

      @Override
     int MonthlyFee(){
        return 2500;
     }

      @Override
      int totalFee(){
        int normalTotal = super.totalFee();

        if(months>=6)
        {
            return normalTotal - months*2500 / 100;
        }

        return months*2500;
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
     
      @Override
      boolean freeze(int days) throws FreezeLimitException{
        if((days +  MAX_FREEZE_DAYS )<=30 )
        {
            return true;
        }
        else{
            throw new FreezeLimitException("Freeze limit exceeded "+(getFrozenDays-days));
        }

      }

      @Override
      int getFrozenDays()
      {
        return MAX_FREEZE_DAYS;
      }


}
