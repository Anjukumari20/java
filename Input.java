import java.*;
import java.util.Scanner;
class Input{
 public static void main(String args[]){
    Scanner sc =new Scanner(System.in);
    System.out.println("enter a value");
    int a =sc.nextInt();
    System.out.println("enetr b value");
    int b=sc.nextInt();
    System.out.println(a);
    //int res= (a<b)?b:a;
    //System.out.println(res);
    if(a<=b){
        System.out.println("greater is:"+a);
    }
    else{
        System.out.println(b);
    }




 }
}