
import java.util.Scanner;

public class GcdOrHcf {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter n1 :");
       int n1=sc.nextInt(); 
       System.out.print("Enter n2 :");
       int n2=sc.nextInt(); 
    //    int gcd=1;
    //    for(int i=Math.min(n1,n2);i>=1;i--){
    //     if(n1%i==0 && n2%i==0){
    //         gcd=i;
    //         break;
    //     }
    //    }
    //    System.out.println(gcd);
        int gcd=0;
    while(n1>0 && n2>0){
        if(n1>n2) n1=n1%n2;
        else{
            n2=n2%n1;
        }
        if(n1==0){
            gcd=n2;
        }else{
            gcd=n1;
        }

    }
    System.out.println(gcd);
    }
}
