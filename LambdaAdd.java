import java.util.*;
interface Addition{
    int add(int a,int b);
}
public class LambdaAdd {
    public static void main(String args[])
{
    Scanner s=new Scanner(System.in);
    System.out.println("enter a number:");
    int num=s.nextInt();
    System.out.println("enter a number:");
    int num1=s.nextInt();
    Addition plus = (a,b)-> {
    return a+b;
    };
    System.out.println("addition:"+plus.add(num,num1));

}

    
}
