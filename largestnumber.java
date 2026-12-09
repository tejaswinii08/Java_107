import java.util.Scanner;
public class largestnumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the first number:");
        int n1=sc.nextInt();
        System.out.println("Enter the second number:");
        int n2=sc.nextInt();
        if(n1>n2){
            System.out.println(n1 + " is the largest number.");
        }else{
            System.out.println(n2 + " is the largest number.");
        }
        sc.close();
    }
}
