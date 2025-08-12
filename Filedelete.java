import java.io.*;
import java.io.IOException;
public class Filedelete {
    public static void main(String args[]){
        
            File obj=new File("anju.txt");
            if(obj.delete()){
                System.out.println("file deleted: "+obj.getName());
            }
            else{
                System.out.println("failed to delete");
            }
        
    }
}
