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
        int secondlarge=arr[0];
        for(int i=0;i<N;i++){
            if(arr[i]>large){
                secondlarge =large;
                large=arr[i];

            }
            else if(arr[i]>secondlarge && arr[i] != large){
                secondlarge =arr[i];
            }
        }
        System.out.println("Largest number :"+large+" Second largest number:"+secondlarge);



        for(int i=0;i<N;i++){
            for(int j=i+1;j<N;j++){

                if(arr[i] ==arr[j]){
                    System.out.println("Duplicate Element in the array: "+arr[i]);
                }


            }
        }
        sc.close();
    }
}
