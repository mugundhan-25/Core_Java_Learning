import java.util.*;
class Secondlarge{
    public static void main(String args[]){
        ArrayList<Integer> arr = new ArrayList<>();
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter No of Elements You Want to Enter: ");
        int n=obj.nextInt();
        for(int i=0;i<n;i++){
            int a=obj.nextInt();
            arr.add(a);
        }

        System.out.print("ARRAY: ");
        System.out.println(arr);
        int l=Integer.MIN_VALUE;
        int sl=Integer.MIN_VALUE;
        //  System.out.println(l);
        for(int x : arr){
        if(x > l)
        {
          sl=l;
          l=x;
        }
        else if( x > sl && x!=l)
        {
          sl=x;
        }
      }
      System.out.println("Largest value: "+l);
      System.out.println("Second Largest value: "+sl);
    }
}
      


