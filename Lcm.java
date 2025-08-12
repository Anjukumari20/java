
import java.util.*;
import java.lang.*;
public class Lcm {
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        System.out.println("enter no.of array emelments are:");
        int n=s.nextInt();
        int arr[]=new int[n];
        System.out.println("enter elemnets:");
        for(int i=0 ;i<=n ;i++)
        {
            arr[i]=s.nextInt();
        }
        System.out.println("elements are:");
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]);
        }
        System.out.println("enter no.of operations to perform");
        int o=s.nextInt();
        System.out.println("enter 2 values in a array range");
        int a,b=s.nextInt();
        

    }
}
