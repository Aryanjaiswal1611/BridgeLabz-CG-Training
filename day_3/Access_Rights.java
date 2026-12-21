import java.util.Scanner;

public class Access_Rights {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read permission code (supports plain number or labeled input like "Permission Code: 5")
        int code = 0;
        boolean found = false;
        while (sc.hasNext()) {
            if (sc.hasNextInt()) {
                code = sc.nextInt();
                found = true;
                break;
            } else {
                sc.next();
            }
        }

        if (!found) {
            System.out.println("Invalid input: permission code not provided.");
            sc.close();
            return;
        }

        // Paired number-flag checks: View = 1, Edit = 2, Delete = 4
        boolean canView = (code & 1) == 1;
        boolean canEdit = (code & 2) == 2;
        boolean canDelete = (code & 4) == 4;

        System.out.println("Code " + code + " -> View: " + (canView ? "Yes" : "No")
                + " | Edit: " + (canEdit ? "Yes" : "No")
                + " | Delete: " + (canDelete ? "Yes" : "No"));

        sc.close();
    }
}
