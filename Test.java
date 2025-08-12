import java.*;
import java.util.ArrayList;
public class Test {
    public static void main(String args[]){
     ArrayList<String> s=new ArrayList<>();
     ArrayList<String> list=new ArrayList<>();

     s.add("Anju");
     s.add("Anju");
     list.addAll(s);
     list.add("prem");
     System.out.println(s);
      System.out.println(list);
      System.out.println(s.get(0));
      for( String k:list){
        System.out.println(k);
      }
      


    }
    
}
