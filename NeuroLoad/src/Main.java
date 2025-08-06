import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("🔗 Enter target URL (e.g., http://localhost:5000): ");
        String url = sc.nextLine();

        System.out.println("👥 Number of virtual users: ");
        int users = sc.nextInt();

        System.out.println("🔁 Requests per user: ");
        int requests = sc.nextInt();

        LoadTester tester = new LoadTester(url, users, requests);
        tester.startTest();

        sc.close();
    }
}
