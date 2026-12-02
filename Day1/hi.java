class Company{
    int EmpSal;
    int EmpID;
    String EmpName;
    Company(int EmpID, int EmpSal, String EmpName){
        this.EmpID = EmpID;
        this.EmpSal = EmpSal;
        this.EmpName = EmpName;
    }
    void Empdetails(){
     System.out.println("Employee ID "+EmpID);   
     System.out.println("Employee Name "+EmpName);   
     System.out.println("Employee Salary "+EmpSal);   
    }
}
public class hi {
    public static void main(String[] args) {
        Company e1 = new Company(101,50000,"Teja");       
        Company e2 = new Company(102,50000,"Kavya");       
        Company e3 = new Company(103,50000,"Nishitha");     
        
        
        e1.Empdetails();
        e2.Empdetails();
        e3.Empdetails();
    }
}
