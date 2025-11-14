
import java.util.Scanner;

public class CheckPrime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number :");
        int num=sc.nextInt();

        int a=0;
        for(int i=2;i<num;i++){
            if(num%i==0){
                a=1;
                // System.out.println("not");
            }
        }if(a==0){
            System.out.println("prime");
        }else{
            System.out.println("not");
        }
    }
}
