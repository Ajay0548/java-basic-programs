
import java.util.Scanner;

public class SumOfNum {
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter number :");
    int num=sc.nextInt();
    int sum=0;
    for(int i=0;i<=num;i++){
        sum+=i;
    }
    System.out.println(sum);
   } 
}
