import java.util.Scanner;
public class nestedif {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your marks:");
        int marks=sc.nextInt();
        if (marks>=30){
            if (marks>=85){
                System.out.println("You passed with distinction!");
            }else{
                System.out.println("You passed with first class!");
            }
        }else{
            System.out.println("You failed!");
        }
        sc.close();
    }
}
