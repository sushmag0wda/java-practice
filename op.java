// if marks is 91-100 distinction if 81-90 then 
// distinction 61-80 first class 41-60 second class 
// if 35-40 pass for 0 to 34 fail

// program to check weather a number is +ve or _ve 

// even or odd 
public class op {
    public static void main(String[] args) {
        int marks = 75;

        if (marks > 100 || marks < 0) {
            System.out.println("Invalid marks");
        } else if (marks >= 81) {
            System.out.println("Distinction");
        } else if (marks >= 61) {
            System.out.println("First Class");
        } else if (marks >= 41) {
            System.out.println("Second Class");
        } else if (marks >= 35) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
}
