class AddUsingFunctions{
    public static int add(int a,int b){
        int result=a+b;
        return result;
    }
    public static void main(String[] args){
        int a,b,result;
        a=10;
        b=20;
        result=add(a,b);
        System.out.println(result);
    }
}