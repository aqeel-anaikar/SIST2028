class Z{
    int a =100;
}
interface A{
    void show();
}
interface B{}
class C extends Z implements A,B{
    public  void show(){
        System.out.println("Showing");
    }
}
public class hi{
    public static void main(String[] args) {
       C c = new C();
       c.show();
    }
}