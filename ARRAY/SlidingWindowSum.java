import java.util.Scanner;

class SlidingWindowSum{
    public static void main(String args[]) {
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n=obj.nextInt();
        int []arr=new int[n];
        System.out.println("Enter array elements: ");
        for(int i=0;i<n;i++){
            arr[i]=obj.nextInt();
        }
        System.out.print("Enter the number of elements you want to add: ");
        int k=obj.nextInt();
        int maxval=0;
        for(int i=0;i<=n-k;i++){
            int sum=0;
            for(int j=i;j<i+k;j++){
                sum+=arr[j];
            }
            if(sum>maxval){
                maxval=sum;
            }
        }
        System.out.print("The maximum value: ");
        System.out.print(maxval);
    }
    }
