import java.util.Scanner;
public class Matrix {
    public static void main(String args[])
    {
        System.out.println("enter rows and columns of matrix1:");
        Scanner arr=new Scanner(System.in);
        int r1=arr.nextInt();
        int c1=arr.nextInt();
        System.out.println("enter array elements:");
        int[][] m1=new int[r1][c1];
        for(int i=0;i<r1;i++)
        {
          for(int j=0;j<c1;j++)
          {
            m1[i][j]=arr.nextInt();
          }
        }
        System.out.println(" array elements of m1 are:");
        for(int i=0;i<r1;i++)
        {
          for(int j=0;j<c1;j++)
          {
           System.out.println(m1[i][j]);
          }
        }
        System.out.println("enter rows and columns of matrix2:");
        int r2=arr.nextInt();
        int c2=arr.nextInt();
        System.out.println("enter array elements:");
        int[][] m2=new int[r2][c2];
        for(int i=0;i<r2;i++)
        {
          for(int j=0;j<c2;j++)
          {
            m2[i][j]=arr.nextInt();
          }
        }
        System.out.println("m2 element:");
        for(int i=0;i<r2;i++)
        {
          for(int j=0;j<c2;j++)
          {
            System.out.println(m2[i][j]);
          }
        }

            arr.close();
        
    }

    
}
