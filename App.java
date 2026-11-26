import java.util.*;
/*
Accept student name and roll number.
Accept marks for five subjects.
Calculate total marks and percentage.
Calculate grade based on percentage.
Display pass/fail status
Find the highest and lowest subject marks.
Allow the user to enter another student's details.
Display a final student result.
*/

public class App{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        char choice;
        do{

            System.out.print("Enter Student Name:");
            String name = sc.nextLine();

            System.out.print("Enter Student Enrollment No:");
            String roll = sc.next();

            int marks[] = new int[5];
            int high = Integer.MIN_VALUE;
            int low = Integer.MAX_VALUE;

            for(int i=0;i<marks.length;i++){
                System.out.print("Enter marks for "+(i+1)+" subject:");
                marks[i] = sc.nextInt();
            }

            float sum = 0;
            for(int i=0;i<marks.length;i++){
                sum += marks[i];

                if(marks[i] > high){
                    high = marks[i];
                }

                if(marks[i] < low){
                    low = marks[i];
                }
            }
            
            String grade;
            String status;
            float percentage = (sum/500.0f) * 100.0f;

            if(percentage >= 90){
                grade = "A+";
            }else if((percentage < 90) && (percentage >= 80)){
                grade = "A";
            }else if((percentage < 80) && (percentage >= 70)){
                grade = "B";
            }else if((percentage < 70) && (percentage >= 60)){
                grade = "C";
            }else if((percentage < 60) && (percentage >= 30)){
                grade = "D";
            }else{
                grade = "F";
            }

            if(grade.equals("F")){
                status = "Fail";
            }else{
                status = "Pass";
            }
            System.out.println("-----------------FINAL RESULT------------------------\n");
            System.out.println("Name:          "+name);
            System.out.println("Roll No:       "+roll);
            System.out.println("-----------------------------------------------------");
            System.out.println("Total Marks:   "+sum+"/500");
            System.out.println("Percentage:    "+percentage);
            System.out.println("Highest Marks: "+high);
            System.out.println("Lowest Marks:  "+low);
            System.out.println("Grade:         "+grade);
            System.out.println("Status:        "+status);
            System.out.println("-----------------------------------------------------");

            System.out.print("Do you want to continue? (Y/N)");
            choice = sc.next().charAt(0);
            sc.nextLine();
        }while(choice == 'Y' || choice == 'y');
    }
}