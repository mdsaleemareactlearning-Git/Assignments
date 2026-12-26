import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {

        System.out.println("Enter number of elements");
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int[] arr= new int[N];
        System.out.println("Enter "+ N+ " Elements");
        for(int i=0;i<N;i++)
        {
            arr[i]= sc.nextInt();
        }

        int large=arr[0];
        for(int i=0;i<N;i++){
            if(arr[i]>large){
                large=arr[i];
            }
        }



        System.out.println("Largest number in the Array is :"+large);

        sc.close();
    }
}
