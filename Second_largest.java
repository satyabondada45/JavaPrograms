
import java.util.Arrays;

class second{
    public static int sl(int[] arr){
        int largest=Integer.MIN_VALUE;
        int second_largest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                second_largest=largest;
                largest=arr[i];
                
            }else if(arr[i]>largest && arr[i]!=largest){
                second_largest=arr[i];
            }
        }
        return second_largest;
    }
    public static void main(String[] args){
         int[] arr={1,2,3,4,7,8};
         int result=sl(arr);
         System.out.println(Arrays.toString(arr));
         System.out.println("THE SECOND LARGEST NUMBER IN ARRAY IS : "+result);
    }
}