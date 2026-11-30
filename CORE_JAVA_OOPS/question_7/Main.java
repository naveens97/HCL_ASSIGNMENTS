import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int roleType = scan.nextInt();
        int requiredLevel = scan.nextInt();
        AccessControl ac;
        if (roleType == 1) {
            ac = new Developer();
        } else if (roleType == 2) {
            ac = new Manager();
        } else {
            ac = new Administrator();
        }
        System.out.println("Role: " + ac.getRole());
        System.out.println("Access Level: " + ac.getAccessLevel());
        System.out.println("Can Access: " + ac.canAccess(requiredLevel));
    }
}
