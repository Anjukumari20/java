import java.io.File;
import java.io.IOException;
public class Filecreate {
    public static void main(String args[])
    {
        try{
            File obj=new File("anju.txt");// File obj=new File("D;\\anju(4thsem)\\java\\practice programs\\anju.txt");
            if(obj.createNewFile())
            {
                System.out.println("file created: "+ obj.getName());
            }
            else{
                System.out.println("file exsiting");
            }
        }
        catch(IOException e){
            System.out.println("error occured");
            e.printStackTrace();
        }
    }
}
