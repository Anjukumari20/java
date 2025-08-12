import java.util.*;
import java.lang.*;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
public class DateFormatter {
    public static void main(String args[]){
        LocalDateTime dt=LocalDateTime.now();
        System.out.println(" before formatting:"+dt);
        DateTimeFormatter f= DateTimeFormatter. ofPattern("dd-mm-yyyy HH:ss");
        String formattedDate=f.format(f);
        System.out.println("after formatting:"+f);
    }
}
