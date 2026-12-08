import java.util.Arrays;
public class Qsort {
    public static int partition(int[]arr, int low, int hig){
        int piovt = arr[hig];
        int i = low-1;
        for (int j = low; j < hig; j++) {
            if(arr[j]<piovt){
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }    
        }
        //place the pivot 
        int temp = arr[i+1];
        arr[i+1] = arr[hig];
        arr[hig] = temp;
        return i+1;
    }
    public static void QuickSort(int[]arr, int low,int hig){
        if(low<hig){
            int pi = partition(arr,low,hig);
            QuickSort(arr,low,pi-1);
            QuickSort(arr,pi+1,hig);
        }
    }
    public static void main(String[] args) {
        int[]arr = {5,4,30,2,1};
        QuickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}
