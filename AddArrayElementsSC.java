import java.util.Scanner;

class AddArrayElementsSC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0, d, e;
        // array creation
        System.out.print("ENTER NUMBER OF ELEMENTS:");
        int a = sc.nextInt();
        int[] arr = new int[a];

        // Inserting elements
        System.out.println("====ENTER " + a + " ELEMENTS:=====");
        for (int i = 0; i < arr.length; i++) {
            System.out.print("ENTER ELEMENT " + (i + 1) + ":");
            arr[i] = sc.nextInt();
        }
        // Showing array
        System.out.println("ARRAY ELEMENTS ARE:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Element " + i + ":" + "[" + arr[i] + "]");
        }
        // ADDING INDEXES
        System.out.println("==========SUM==========");
        System.out.print("ENTER ARRAY ELEMENTS Index:");
        d = sc.nextInt();
        System.out.print("ENTER  ANOTHER ARRAY ELEMENTS Index:");
        e = sc.nextInt();
        sum = arr[d] + arr[e];
        System.out.println("SUM OF ARRAY INDEXES:" + sum);
        sc.close();
    }

}
