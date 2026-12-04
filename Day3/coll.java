import java.util.*;

public class coll {
    public static void main(String[] args) {
        ArrayList<Integer> lis = new ArrayList<>();        
        lis.add(123);        
        lis.add(124);
        lis.add(125);
        lis.add(126);
        
        lis.set(1, 999);
        lis.remove(2);
        lis.remove(Integer.valueOf(126));
        lis.clear();
        System.out.println(lis);
    }
}
