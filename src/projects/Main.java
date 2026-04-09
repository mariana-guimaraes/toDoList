package projects;
import java.util.Scanner;
import entities.TaskManager;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		TaskManager taskManager = new TaskManager();
		int option;
		
		do {
			System.out.println("\n----- Menu -----");
			System.out.println("1. Create a task");
			System.out.println("2. List of the tasks");
			System.out.println("3. Update a task");
			System.out.println("4. Delete a task");
			System.out.println("5. Show completed tasks");
			System.out.println("6. Show tasks by priority");
			System.out.println("0. Exit");
			System.out.print("Type a number: ");
			option = sc.nextInt();
			sc.nextLine();

			switch (option){
			case 1:
				System.out.print("Task description: ");
				String description = sc.nextLine();
				System.out.print("Priority number: ");
				int priority = sc.nextInt();
				sc.nextLine();
				taskManager.addTask(description, priority);
				break;

			case 2:
				taskManager.listTasks();
				break;

			case 3:
				System.out.print("Choose the position of the task on the list: ");
				int updateIndex = sc.nextInt();
				System.out.print("Completed task? (true/false): ");
				boolean isCompleted = sc.nextBoolean();
				taskManager.updateTask(updateIndex, isCompleted);
				break;

			case 4:
				System.out.print("Choose the position of the task on the list: ");
				int deleteIndex = sc.nextInt();
				taskManager.deleteTask(deleteIndex);
				break;

			case 5:
				taskManager.listCompletedTasks();
				break;

			case 6:
				taskManager.listByPriority();
				break;

			case 0:
				System.out.println("You've left.");
				break;

			default:
				System.out.println("Invalid option. Try again.");
			}
		}
		while (option != 0);
		sc.close();
	}
}