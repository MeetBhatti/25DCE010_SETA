package club.model;
public interface Freezable {
   public  final int MAX_FREEZE_DAYS = 30;

     boolean freeze(int days) throws FreezeLimitException; 
    
     int getFrozenDays();
}


