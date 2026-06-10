import java.util.Scanner;
public class Task3 {
    public static String getResponse(String input) {
        input = input.toLowerCase();
        if (input.contains("hello") || input.contains("hi")) {
            return "Hello! How can I help you today?";
        }
        else if (input.contains("name")) {
            return "I am an AI Chatbot created in Java.";
        }
        else if (input.contains("java")) {
            return "Java is a popular object-oriented programming language.";
        }
        else if (input.contains("college")) {
            return "A college is an educational institution that provides higher education.";
        }
        else if (input.contains("course")) {
            return "There are many courses such as BTech, BCA, MCA, MBA, etc.";
        }
        else if (input.contains("time")) {
            return "Sorry, I cannot access real-time data in this version.";
        }
        else if (input.contains("bye")) {
            return "Goodbye! Have a great day.";
        }
        else {
            return "Sorry, I don't understand that. Please ask another question.";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== AI CHATBOT =====");
        System.out.println("Type 'bye' to exit.");
        while (true) {
            System.out.print("\nYou: ");
            String userInput = sc.nextLine();
            String response = getResponse(userInput);
            System.out.println("Bot: " + response);
            if (userInput.equalsIgnoreCase("bye")) {
                break;
            }
        }
        sc.close();
    }
}