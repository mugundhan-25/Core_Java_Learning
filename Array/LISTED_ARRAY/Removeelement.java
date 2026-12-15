import java.util.*;
class Removeelement{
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


        System.out.println("ENTER NUMBER YOU WANT TO REMOVE: ");
        int b=obj.nextInt();
        l.remove(Integer.valueOf(b));
        System.out.println("NUMBER REMOVED ");
        System.out.print("ARRAY AFTER NUMBER REMOVED: ");
        System.out.println(l);


       
    }
}
