class Bank_Acc{
    private int ac_bal= 150000;

    int cardholder(){
        return ac_bal;
    }

}

public class hi {
    public static void main(String[] args) {
        Bank_Acc Thirusenvan = new Bank_Acc();
        System.out.println(Thirusenvan.cardholder());
    }
}
