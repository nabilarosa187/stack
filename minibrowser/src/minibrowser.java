import java.util.Stack;
import java.util.Scanner;
public class minibrowser {
    public static void main(String[] args) throws Exception {
     Scanner scanner = new Scanner(System.in) ;
     Stack<String> history = new Stack<>();

     String currentUrl = null;
     int choice ;

     do {
        System.out.println("\n=======Mini Browser======");
        System.out.println("1.Enter the Url");
        System.out.println("2.Back to previous Url");
        System.out.println("3.Show the Current Url");
        System.out.println("4.Show history of visited Urls");
        System.out.println("5.Exit");
        System.out.print("Enter your choice: ");
        choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
            System.out.print("Enter Url: ");
            String Url = scanner.nextLine();
            if (currentUrl !=null){
                history.push (currentUrl);
            }
            currentUrl = Url;
            System.out.println("Navigated to: " +  currentUrl);
            break;

            case 2:
            if (!history.isEmpty()) {
                currentUrl=history.pop();
                System.out.println("Back to: " + currentUrl);

            }else{
                System.out.println("No previous Url!");

            }
            break;

            case 3:
            if (currentUrl != null) {
                System.out.println("currentUrl: " + currentUrl);
            }
            break;

            case 4:
            if (!history.isEmpty()|| currentUrl !=null) {
                System.out.print("history: ");
                for (String h : history) {
                    System.out.print(h + ",");
                }
                if (currentUrl !=null) {
                    System.out.print("currentUrl");
                }
                System.out.println();
            }else{
                System.out.println("No history avaibable.");
            }
            break;

            case 5:
            System.out.println("Exiting program......");

            break;
            default:
            System.out.println("Invalid choice! Try again.");
            }
            } while (choice !=5);

            scanner.close();
            }
        }
    
