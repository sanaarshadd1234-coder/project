import java.util.*;

class Task {
    String title;
    String subject;
    String deadline;
    int priority;
    boolean completed;

    public Task(String title, String subject, String deadline, int priority) {
        this.title = title;
        this.subject = subject;
        this.deadline = deadline;
        this.priority = priority;
        this.completed = false;
    }

    public String toString() {
        String status = completed ? "Completed" : "Pending";
        return title + " | " + subject + " | " + deadline +
                " | Priority: " + priority + " | " + status;
    }
}

class Action {
    String type;
    Task task;

    public Action(String type, Task task) {
        this.type = type;
        this.task = task;
    }
}
public class StudyPlanner {
    ArrayList<Task> tasks = new ArrayList<>();
    Stack<Action> history = new Stack<>();
    PriorityQueue<Task> pq = new PriorityQueue<>(
            (a, b) -> b.priority - a.priority
    );
    public void addTask(Scanner sc) {
        System.out.print("Enter title: ");
        String title = sc.nextLine();

        System.out.print("Enter subject: ");
        String subject = sc.nextLine();

        System.out.print("Enter deadline: ");
        String deadline = sc.nextLine();
        System.out.print("Enter priority (3-High, 2-Medium, 1-Low): ");
        int priority = sc.nextInt();
        sc.nextLine();
        Task t = new Task(title, subject, deadline, priority);

        tasks.add(t);
        pq.add(t);
        history.push(new Action("add", t));

        System.out.println("Task added successfully!");
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println(i + ". " + tasks.get(i));
        }
    }

    public void deleteTask(Scanner sc) {
        viewTasks();

        System.out.print("Enter task index to delete: ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index >= 0 && index < tasks.size()) {
            Task removed = tasks.remove(index);
            history.push(new Action("delete", removed));
            System.out.println("Task deleted.");
        } else {
            System.out.println("Invalid index.");
        }
    }

    public void markComplete(Scanner sc) {
        viewTasks();

        System.out.print("Enter task index to mark complete: ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).completed = true;
            history.push(new Action("complete", tasks.get(index)));
            System.out.println("Task marked as completed.");
        } else {
            System.out.println("Invalid index.");
        }
    }

    public void viewPriorityTasks() {
        PriorityQueue<Task> temp = new PriorityQueue<>(pq);

        System.out.println("Tasks by Priority:");

        while (!temp.isEmpty()) {
            System.out.println(temp.poll());
        }
    }

    public void sortByDeadline() {
        tasks.sort(Comparator.comparing(t -> t.deadline));
        System.out.println("Tasks sorted by deadline.");
    }

    public void undo() {
        if (history.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        Action last = history.pop();

        if (last.type.equals("add")) {
            tasks.remove(last.task);
        }
        else if (last.type.equals("delete")) {
            tasks.add(last.task);
        }
        else if (last.type.equals("complete")) {
            last.task.completed = false;
        }

        System.out.println("Last action undone.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StudyPlanner planner = new StudyPlanner();

        while (true) {

            System.out.println("\n===== Study Planner Menu =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Mark Task Complete");
            System.out.println("5. View Priority Tasks");
            System.out.println("6. Sort by Deadline");
            System.out.println("7. Undo Last Action");
            System.out.println("8. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    planner.addTask(sc);
                    break;

                case 2:
                    planner.viewTasks();
                    break;

                case 3:
                    planner.deleteTask(sc);
                    break;

                case 4:
                    planner.markComplete(sc);
                    break;

                case 5:
                    planner.viewPriorityTasks();
                    break;

                case 6:
                    planner.sortByDeadline();
                    break;

                case 7:
                    planner.undo();
                    break;

                case 8:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
