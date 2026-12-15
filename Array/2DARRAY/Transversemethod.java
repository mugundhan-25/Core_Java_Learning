import java.util.*;
class Transversemethod{
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
        System.out.print("ENTER SIZE OF THE ARRAY ");
        int a=obj.nextInt();
        System.out.print("ENTER SIZE OF THE INNER ARRAY's ");
        int b=obj.nextInt();
        System.out.println("ENTER THE VALUES OF THE ARRAY ");
        int[][]arr=new int[a][b];
        int[][]arrt=new int[a][b];
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                arr[i][j]=obj.nextInt();
            }
            System.out.println();
        }
        System.out.println("GIVEN MATRIX");
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                arrt[i][j]=arr[j][i];
            }
        }
        System.out.println("TRANSVERSE MATRIX");
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                System.out.print(arrt[i][j]+" ");
            }
            System.out.println();
        }
}
}