package objectOrientedProgramming;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExercisesType {
	private ArrayList<String> exercises;
	private String exercise;
	private String exerciseTypeName;
	private Scanner scanner = new Scanner(System.in);

	public ExercisesType(String exerciseTypeName) { // Constructor to initialize exercise type with its name.
		exercises = new ArrayList<String>();
		this.exerciseTypeName = exerciseTypeName;
	}

	public void showInfo() { // Displays the list of exercises.

		System.out.println("####################################");
		for (int i = 1; i <= exercises.size(); i++) {
			System.out.println(i + ". " + exercises.get(i - 1));
		}
		System.out.println("####################################");
	}

	public void addExercise() { // Adds a new exercise to the list.

		System.out.println("Enter the name of the exercise or enter 0 to go back: ");
		exercise = scanner.nextLine();
		if ("0".equals(exercise))
			return;
		exercises.add(exercise);

	}

	public boolean deleteExercise() { // Deletes an exercise from the list.

		boolean flag = false;
		do {
			System.out.println("Enter the number of the exercise that you want to delete or enter 0 to go back: ");
			showInfo();
			flag = true;
			try {

				int index = scanner.nextInt();
				scanner.nextLine();
				if (index == 0) {
					System.out.println("Operation cancelled.");
					return false;
				} else if (index < 0 || index > exercises.size()) {
					System.err.println("<Number is not within the range>");
					flag = false;
				} else {
					exercises.remove(index - 1);
				}
			} catch (InputMismatchException e) {
				System.err.println("<Just enter an integer>");
				scanner.next();
				flag = false;
			}
		} while (flag == false);
		return true;
	}
	// Gets and sets the name of the exercise type.

	public String getExerciseTypeName() {
		return exerciseTypeName;
	}

	public void setExerciseTypeName(String exerciseTypeName) {
		this.exerciseTypeName = exerciseTypeName;
	}

	public ArrayList<String> getExercises() { // Gets the list of exercises.

		return exercises;
	}

}
