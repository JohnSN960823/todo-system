
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        while (true) {
            System.out.println("========================");
            System.out.println("   待辦事項管理系統");
            System.out.println("========================");
            System.out.println("1. 新增任務");
            System.out.println("2. 顯示任務");
            System.out.println("3. 完成任務");
            System.out.println("4. 刪除任務");
            System.out.println("0. 離開系統");
            System.out.print("請輸入選項：");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("請輸入任務：");
                    String task = sc.nextLine();
                    manager.addTask(task);
                    break;

                case 2:
                    manager.showTasks();
                    break;

                case 3:
                    System.out.print("請輸入完成任務編號：");
                    int done = sc.nextInt();
                    manager.completeTask(done - 1);
                    break;

                case 4:
                    System.out.print("請輸入刪除任務編號：");
                    int del = sc.nextInt();
                    manager.deleteTask(del - 1);
                    break;

                case 0:
                    System.out.println("系統已離開");
                    return;

                default:
                    System.out.println("輸入錯誤");
            }
        }
    }
}
