import java.util.*;
import java.util.Scanner;
//import java.lang.*;
public class InputArray {
    public static void main(String args[]){
        Scanner s =new Scanner(System.in);
        System.out.println("enter array size:");
        int size =s.nextInt(); 
        int [] arr=new int[size];
        System.out.println("enter array elements:");
        for(int i=0;i<size;i++)
        {
            arr[i]=s.nextInt();
        }
        System.out.print("array elements are:");
        for(int i=0;i<size;i++)
        {
            System.out.print(" "+arr[i]);
        }
       //searching for an element in array
       System.out.println("enter element to search: ");
       int s=s.nextInt();
       for(int var:arr)
       {
        if(var==s)
        {
            System.out.println("element found");

        }
        else{
            System.out.println("not found");
        }
       }
       
    }
}
