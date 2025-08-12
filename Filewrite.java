import java.io.*;
import java.io.IOException;
public class Filewrite {
    public static void main(String args[]){
        try{
            FileWriter obj=new FileWriter("anju.txt");
            obj.write("hey this is anju");
            obj.close();
            System.out.println("written successfully");
        }
        catch(IOException e){
            System.out.println("eeror occured");
            e.printStackTrace();
        }
    }
    
}
