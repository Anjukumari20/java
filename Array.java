import java.util.Scanner;
public class Array
{
    public static void main(String args[])

    {
        Scanner arr = new Scanner(System.in);
        int row=arr.nextInt();
        int col=arr.nextInt();
        int [][] max=new int[row][col];
        System.out.println("enter array elements:");
        for( int i =0;i<row;i++)
        {
            for(int j = 0; j < col ; j++)
            {
                max[i][j]=arr.nextInt();
            }
            
        }
        System.out.println("array elements are:");
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                System.out.print(max[i][j]);
            }
        }
        System.out.println();
    
    }
}