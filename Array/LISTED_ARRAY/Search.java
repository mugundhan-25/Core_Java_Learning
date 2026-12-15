import java.util.*;
class Search{
    public static void main(String args[]){
        ArrayList<Integer> l = new ArrayList<>();
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter No of Elements You Want to Enter: ");
        int n=obj.nextInt();
        for(int i=0;i<n;i++){
            int a=obj.nextInt();
            l.add(a);
        }

        System.out.print("ARRAY: ");
        System.out.println(l);
        System.out.println("ARRAY ELEMENTS: ");
        for(int x:l){
             System.out.println(x+" ");
            }
        
        System.out.print("Enter Number You want to search: ");
        int a=obj.nextInt();
        boolean f=false;
        for(int i=0;i<n;i++){
            if(a==l.get(i)){
                System.out.print("Number present at index "+i);
                f=true;
            }
        }
        if(f==false){
            System.out.print("Number not present");
        }


    }
}
