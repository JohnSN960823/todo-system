import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        while (true) {
            System.out.println("");
            System.out.println("========================");
            System.out.println("     To-Do List Manager");
            System.out.println("========================");
                System.out.println("1. Add Task");
            System.out.println("2. Show Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("0. Exit");
            System.out.print("Please enter your choice:");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task:");
                    String task = sc.nextLine();
                    manager.addTask(task);
                    break;

                case 2:
                    manager.showTasks();
                    break;

                case 3:
                    System.out.print("Enter task number to complete:");
                    int done = sc.nextInt();
                    manager.completeTask(done - 1);
                    break;

                case 4:
                    System.out.print("Enter task number to delete:");
                    int del = sc.nextInt();
                    manager.deleteTask(del - 1);
                    break;

                case 0:
                    System.out.println("System exited.");
                    return;

                default:
                    System.out.println("Invalid input.");
            }
        }
    }
}
