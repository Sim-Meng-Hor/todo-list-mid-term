import Dao.ProductDaoImpl;
import Util.InputUtil;
import Util.ViewUtil;
import service.ProductService;
import service.ProductServiceImpl;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {

    // Static login credentials (email-based)
    private static final String EMAIL = "menghor@gmail.com";
    private static final String PASSWORD = "12345";

    // Simple email regex
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ProductService productService =
                new ProductServiceImpl(new ProductDaoImpl());

        while (true) {
            ViewUtil.header();
            ViewUtil.login();
            System.out.print("Enter Option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    if (login(scanner)) {
                        System.out.println("✅ Login Successful!\n");
                        menuLoop(productService);
                    } else {
                        System.out.println("❌ Invalid email or password.\n");
                    }
                }
                case 0 -> {
                    System.out.println("Goodbye 👋");
                    System.exit(0);
                }
                default -> System.out.println("Invalid option. Try again.\n");
            }
        }
    }

    // ---------- LOGIN METHOD ----------
    private static boolean login(Scanner scanner) {

        System.out.print("Enter email: ");
        String inputEmail = scanner.nextLine().trim();

        // Validate email format
        if (!EMAIL_PATTERN.matcher(inputEmail).matches()) {
            System.out.println("❌ Invalid email format!");
            return false;
        }

        System.out.print("Enter password: ");
        String inputPass = scanner.nextLine();

        return EMAIL.equals(inputEmail) && PASSWORD.equals(inputPass);
    }

    // ---------- MENU LOOP ----------
    private static void menuLoop(ProductService productService) {
        while (true) {
            ViewUtil.printMenu();
            int option = InputUtil.getInteger("Enter Menu : ");

            switch (option) {
                case 0 -> {
                    return; // back to login menu
                }
                case 1 -> ViewUtil.viewAll(productService);
                case 2 -> ViewUtil.SearchById(productService);
                case 3 -> ViewUtil.addProduct(productService);
                case 4 -> ViewUtil.updateProductById(productService);
                case 5 -> ViewUtil.DeleteTaskById(productService);
                default -> System.out.println("Invalid Menu..!");
            }
        }
    }
}
