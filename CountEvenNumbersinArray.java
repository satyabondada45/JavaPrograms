

class CountEvenNumbersinArray {
    public static int evencount(int[] arr){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        int[] arr={1,2,4,7,8};
        int result=evencount(arr);
        System.out.println("The count of even numbers in array is :"+result);
    }
}
