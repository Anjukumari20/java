import java.util.ArrayList;

public class collection {
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>();
        a.add("prem chandva");
        a.add("sumni");
        a.add("anjua");
        a.add("Punami");

       // System.out.println(a);

       for(String names : a)
       {
         System.out.print(" "+names);
       }
    }
    
}
