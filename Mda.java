import java.util.Scanner;
public class Mda {
    public static void main(String[] args){
        Scanner name = new Scanner(System.in);
        System.out.println("enter the no. of rows and cols");
        int row =Integer.parseInt(name.nextLine());
        int col =Integer.parseInt(name.nextLine());
        System.out.println("enter array elements:");
        int[][] arr = new int[row][col];
        

        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                arr[i][j] = name.nextInt();
            }
        }

        System.out.println("Matrix is:");
        
        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
               System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}