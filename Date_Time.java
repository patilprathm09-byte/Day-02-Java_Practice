import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
public class Date_Time {
   public static  void main(String args[]){
     LocalDate loc=LocalDate.now();
    System.out.println("Current Date:"+loc);
    LocalTime locT=LocalTime.now();
    System.out.println("Current Time:"+locT);
    Month name=loc.getMonth();
    System.out.println("Month:"+name);
    DateTimeFormatter twelveHourFormat = DateTimeFormatter.ofPattern("hh:mm:ss a");
    DateTimeFormatter twentyFourHourFormat = DateTimeFormatter.ofPattern("HH:mm:ss");
    String Tw=locT.format(twelveHourFormat);
    System.out.println("12hr:"+Tw);
    String twen=locT.format(twentyFourHourFormat);
    System.out.println("24hr:"+twen);
  }
   }

