import java.util.*;
abstract class EmployeeDetails{
    private String name;
    private int eid;
    public EmployeeDetails(String name,int eid)
    {
        this.name=name;
        this.eid=eid;
    }
    abstract void confidentialDetails();
    void commonDeatils()
    {
        System.out.println("name :"+name);
        System.out.println("EMP_ID : "+eid);
    }
}
class HR extends EmployeeDetails{
    private int salary;
    private String per;
    public HR(int salary,String per,String name,int eid)
    {
        super(name,eid);
        this.salary=salary;
        this.per=per;
    }
    void confidentialDetails()
    {
        super.commonDeatils();
        System.out.println("salary : "+salary);
        System.out.println("performance : "+per);
    }
}
public class AbstractDemo {
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("enter details:");
        String name=s.nextLine();
        int id=s.nextInt();
        int sal=s.nextInt();
        String per=s.nextLine();
        //EmployeeDetails r;
        HR r=new HR(sal, per, name, id);
        r.confidentialDetails();



    }
    
}
