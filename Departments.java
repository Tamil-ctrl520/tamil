import java.util.Scanner;

class Departments {

    void showDepartment(int choice) {
        switch(choice) {
            case 1:
                System.out.println("Department: English");
                break;
            case 2:
                System.out.println("Department: History");
                break;
            case 3:
                System.out.println("Department: Philosophy");
                break;
            case 4:
                System.out.println("Department: Languages");
                break;
            default:
                System.out.println("Invalid choice");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Departments d = new Departments();

        System.out.println("Select a Department:");
        System.out.println("1. English");
        System.out.println("2. History");
        System.out.println("3. Philosophy");
        System.out.println("4. Languages");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        d.showDepartment(choice);
    }
}