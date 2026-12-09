import java.util.Scanner;
public class ifelse {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your mark:");
        int age=sc.nextInt();
        if (age>=30){
            System.out.println("Pass");
        }else{
            System.out.println("Fail");
        }
        sc.close();
    }
}
