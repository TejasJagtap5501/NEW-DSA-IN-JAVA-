import java.util.*;

public class chatbot {
    public static void main(String args[]) {
        System.out.println("*******************Welcome to EduChat***********************");
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter exit for end the chat");

        while (true) {
            System.out.print("You:");
            String input = sc.nextLine().toLowerCase();

            if (input.contains("exit") || input.contains("bye")) {
                break;
            } else if (input.contains("admission") || input.contains("process")) {
                System.out.println("Edu:The addmission avalable 1:B.Tech 2:BCA ");
            } else if (input.contains("help") || input.contains("support") || input.contains("contact")) {
                System.out.println("Edu:Which type of help you want ? ");
            } else if (input.contains("information") || input.contains("info")) {
                System.out.println("Edu:The college is too good  ");
            } else {
                System.out.println("I dont Understand you can try again!");
            }

        }
    }

}