import java.util.*;
public class Msort {
    public static void merg(int arr[], int st,int mid, int end){
        ArrayList<Integer> ar = new ArrayList<>();
        int x= st,y= mid+1;
        while (x<=mid && y<=end) {
            if(arr[x]<=arr[y]){
                ar.add(arr[x]);x++;
            }else{
                ar.add(arr[y]);y++;
            }
        }
        while (x<=mid) {
            ar.add(arr[x]);
            x++;
        }
        while (y<=mid) {
            ar.add(arr[y]);
        y++;
        }
        for (int i = 0; i < ar.size(); i++) {
            arr[st+i] = ar.get(i);
        }
    }

    public static void MergeSort(int arr[],int st, int end){
        if(st>=end) return ;
        int mid = (st+end)/2;
        MergeSort(arr,st,mid);
        MergeSort(arr,mid+1,end);
        merg(arr, st, mid, end);
    }
    public static void main(String[] args) {
        int[]arr = {5,3,4,2,1};
        MergeSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}







