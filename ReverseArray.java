
import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter array size :");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.print("Enter Array values :");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        int[] temp=new int[size];
        int j=temp.length;
        for(int i=0;i<arr.length;i++){
            j--;
            temp[j]=arr[i];
           
        }
        for(j=0;j<temp.length;j++){
            System.out.println(temp[j]);
        }
    }
}
