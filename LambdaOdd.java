import java.util.*;
import java.lang.*;
interface LambdaOdd{
   public boolean odd(int n);
}
class Exo{
    
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int num=s.nextInt();
        LambdaOdd m =(n)-> {
            if(n%2==0)
            {
                return true;
            }
            else{
               return false;
            }
           
        };
        System.out.println(m.odd(num));
        
    }
}