import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read customer details
        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        System.out.print("Enter Feedback: ");
        String feedback = sc.nextLine();

        System.out.print("Enter Keyword: ");
        String keyword = sc.nextLine();

        // Validate feedback
        if (feedback.isEmpty()) {
            System.out.println("Invalid Feedback Message");
            return;
        }

        if (feedback.length() > 500) {
            System.out.println("Feedback Exceeds Maximum Length");
            return;
        }

        // Character count
        int characters = feedback.length();

        // Word count
        String[] words = feedback.trim().split("\\s+");
        int wordCount = words.length;

        // Case-insensitive keyword search
        String lowerFeedback = feedback.toLowerCase();
        String lowerKeyword = keyword.toLowerCase();

        int count = 0;
        int index = 0;

        while ((index = lowerFeedback.indexOf(lowerKeyword, index)) != -1) {
            count++;
            index += lowerKeyword.length();
        }

        // Display result
        System.out.println("Customer Name: " + customerName);
        System.out.println("Characters = " + characters);
        System.out.println("Words = " + wordCount);

        if (count > 0) {
            System.out.println("Keyword Found = " + count);
        } else {
            System.out.println("Keyword Not Found");
        }

        sc.close();
    }
}