import java.util.*;
public class IfElseif {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter num: ");
        int marks=sc.nextInt();

       if(marks>=90 && marks<=100){
        System.out.println("Grade A");
       }else if(marks>=70 && marks<=89 ){
        System.out.println("Grade B");
       }else if(marks>=50 && marks<=69){
        System.out.println("Grade C");
       }else if(marks>=35 && marks<=49){
        System.out.println("Grade D");
       }else if(marks>=0 && marks<=34){
        System.out.println("Fail");
       }else{
        System.out.println("Enter Valid Marks");
       }
    }
}


// Grade A if marks >= 90
// Grade B if marks >= 70
// Grade C if marks >= 50
// Grade D if marks >= 35
// Fail, otherwise.