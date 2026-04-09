package entities;

public class Task {
	private String description;
	private boolean isCompleted = false;
	private int priority;

	public Task(String description, int priority) {
		this.description = description;
		this.priority = priority;
	}

	//gets and sets
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean getIsCompleted() {
		return isCompleted;
	}

	public void setCompleted(boolean isCompleted) {
		this.isCompleted = isCompleted;
	}

	public int getPriority() {
		return priority;
	}

	public void setPriority(int priority) {
		this.priority = priority;
	}

	//toString
	public String toString() {
		return "'" + description + "', Priority: " + priority + ", Completed: " + (isCompleted ? "Yes" : "No") + ".";
	}
}