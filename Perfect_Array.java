import java.util.Scanner;

class Perfect_Array{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the array size: ");
        int size=sc.nextInt();
        int a[] = new int[size];

        for(int i=0; i<size; i++){
            System.out.println("Enter the Array Value: ");
            a[i]=sc.nextInt();
        }

        for(int i=0; i<size; i++){
            int sum=0;
            int n=a[i];

             for(int j=1; j<n; j++){
                if(n%j==0){
                    sum=sum+j;
                }
            }
            if(n==sum){
                System.out.println(n + " is a Perfect Number");
            }
            else{
                System.out.println(n + " is not a Perfect Number");
            }
        }

        
    }
}