
import java.util.ArrayList;

public class TaskManager {
    ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String name) {
        tasks.add(new Task(name));
        System.out.println("任務新增成功！");
    }

    public void showTasks() {
        if (tasks.size() == 0) {
            System.out.println("目前沒有任務");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            String status = t.completed ? "[完成]" : "[未完成]";
            System.out.println((i + 1) + ". " + status + " " + t.name);
        }
    }

    public void completeTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).completed = true;
            System.out.println("任務已完成");
        }
    }

    public void deleteTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            System.out.println("任務已刪除");
        }
    }
}
