import java.util.Arrays;

class SumofAllArrayElements{
    public static void main(String[] args){
        int sum=0;
        int[] arr={1,2,3};
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
         System.out.println(Arrays.toString(arr));
        System.out.println("SUM OF ARRAY ELEMENTS IS :"+sum);
    }
}