import java.util.Scanner;
public class grade_evaluation_java{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        
        System.out.println("Please Enter Your Grade (A+/A/A-/B/C/D/F):");
        String grade = input.nextLine();
        
        switch (grade){
            case "A+":
                System.out.println("Your performance: Excellent!");
                break;
            case "A":
                System.out.println("Your performance: Excellent!");
                break;
            case "A-":
                System.out.println("Your performance: Very Good!");
                break;
            case "B":
                System.out.println("Your performance: Good!");
                break;
            case "C":
                System.out.println("Your performance: Passed!");
                break;
            case "D":
                System.out.println("Your performance: Passed!");
                break;
            case "F":
                System.out.println("Your performance: Failed!!");
                break;
            default:
                  System.out.println("Invalid Grade");
        }
        input.close();
    }
}