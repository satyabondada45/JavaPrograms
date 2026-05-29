import java.util.*;
class ArrayReverse{
    public static int[] reverse(int[] arr){
        int[] r=new int[arr.length];
        int j=0;
        for(int i=arr.length-1;i>=0;i--){
            r[j]=arr[i];
            j++;
        }
        return r;
    }
    public static void main(String[] args){
        int[] a={1,2,3,4,5,6};
       int[] result=reverse(a);
        System.out.println(Arrays.toString(result));
    }
}