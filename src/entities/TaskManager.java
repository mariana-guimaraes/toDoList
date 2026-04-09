package entities;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
	private List<Task> tasks = new ArrayList<>();

	//create a task
	public void addTask(String description, int priority) {
		Task task = new Task(description, priority);
		tasks.add(task);
		System.out.println("Created task: " + task);
	}

	//list your tasks
	public void listTasks() {
		if (tasks.isEmpty()) {
			System.out.println("There are no tasks registered.");
		} 
		else {
			for (int i = 0; i < tasks.size(); i++) {
		        System.out.println(i + ". " + tasks.get(i));
			}
		}
	}

	//update task status (completed or not)
	public void updateTask(int position, boolean isCompleted) {
		if (position >= 0 && position < tasks.size()){
			Task task = tasks.get(position);
			task.setCompleted(isCompleted);
			System.out.println("Updated task: " + task);
		} 
		else {
			System.out.println("Task position not valid.");
		}
	}

	//delete tasks
	public void deleteTask(int position) {
		if (position >= 0 && position < tasks.size()) {
			Task task = tasks.remove(position);
			System.out.println("Deleted task: " + task);
		} 
		else {
			System.out.println("Task position not valid.");
		}
	}

	//list completed tasks
	public void listCompletedTasks(){
		boolean found = false;
		for (Task task : tasks) {
			if (task.getIsCompleted()){
				System.out.println(task);
				found = true;
			}
		}
		if (found == false){
			System.out.println("There are no completed tasks.");
		}
	}

	//list tasks by priority
	public void listByPriority() {
		if (tasks.isEmpty()) {
			System.out.println("There are no registered tasks.");
		} 
		else {
			List<Task> sortedTasks = new ArrayList<>(tasks);
			sortedTasks.sort((a, b) -> Integer.compare(a.getPriority(), b.getPriority()));
			for (Task item : sortedTasks) {
				System.out.println(item);
			}
		}
	}
}