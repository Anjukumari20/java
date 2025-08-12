import java.util.*;
interface Counter{
    int wcount(String word,char letter );
}

public class WordCount {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("enter string:");
        String name=s.nextLine();
        System.out.println("enter character:");
        char n=s.next().charAt(0);
        Counter c =(word,letter)->{
            int count=0;
            for(int i=0;i<word.length();i++)
            {
                if(word.charAt(i)==letter){
                    count++;
                }
            }
            //System.out.println("occurence:"+count);
            
            return count;
        };
        System.out.println("occurrence: "+c.wcount(name,n));
        
    }
}





    
    

