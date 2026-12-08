import java.util.Arrays;

public class hi {
    public static void InsertionSort(int nums[]){
        for (int i = 1; i < nums.length; i++) {
            int key = i;
            int x = i-1;
            while (x>=0 && nums[x]>key) {
                nums[x+1] = nums[x];
                x--;
            }nums[x+1] = key;
        }
    }
    public static void main(String[] args) {
        int arr[] ={5,4,3,2,1};
        InsertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}










