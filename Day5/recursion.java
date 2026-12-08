public class recursion {

    public static void func(int x){
        if(x==10)   return ;
        func(++x);
        System.out.println(x);
    }
    public static void main(String[] args) {
        func(0);
    }
}
