import java.util.Scanner;
public class grade {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your mark:");
        int mark=sc.nextInt();
        if (mark>=90 && mark<=100){
            System.out.println("A grade");
        }else if (mark>=80){
            System.out.println("B grade");
        }else if (mark>=70){
            System.out.println("C grade");
        }else if (mark>=60){
            System.out.println("D grade");
        }else if (mark>=50){
            System.out.println("Fail");
        }else{
            System.out.println("Invalid mark. Please enter a mark between 0 and 100.");
        }
        sc.close();
    }
}
