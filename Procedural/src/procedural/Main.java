package procedural;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
	private static ArrayList<String> exerciseTypes = new ArrayList<>();
	// List of lists to store exercises for each type
	private static ArrayList<ArrayList<String>> exercises = new ArrayList<>();
	// Scanner for user input
	private static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		int numberOfTargetMuscles = getNumberOfTargetMuscles();
		if (numberOfTargetMuscles == -1) {
			return;
		}

		for (int i = 0; i < numberOfTargetMuscles; i++) {
			String typeName = getExerciseTypeName(i + 1);
			if (typeName == null) {
				return;
			}
			exerciseTypes.add(typeName);
			exercises.add(new ArrayList<>());
		}
		// Main loop to manipulate exercises

		while (true) {
			int exerciseTypeIndex = getExerciseTypeIndex();
			if (exerciseTypeIndex == -1) {
				return;
			}

			while (true) {
				int operation = getOperation();
				if (operation == -1) {
					return;
				} else if (operation == 4) {
					break;
				}

				handleOperation(exerciseTypeIndex, operation);
			}
		}
	}

	private static int getNumberOfTargetMuscles() { // Method to get the number of target muscles from the user

		System.out.println("Enter the number of muscle target exercises (1-5)");
		System.out.println("Or enter 0 to end the program");
		while (true) {
			try {
				int input = scanner.nextInt();
				scanner.nextLine();
				if (input == 0) {
					System.out.println("Operation cancelled.");
					return -1;
				} else if (input < 1 || input > 5) {
					System.err.println("<Number is not within the range>");
				} else {
					return input;
				}
			} catch (InputMismatchException e) {
				System.err.println("<Just enter an integer>");
				scanner.next();
			}
		}
	}

	private static String getExerciseTypeName(int index) { // Method to get the name of an exercise type from the user

		System.out.println("Enter exercise type number " + index + " name (Upper/Lower..)");
		System.out.println("Or enter 0 to end the program");
		while (true) {
			String typeName = scanner.nextLine();
			if (typeName.equals("0")) {
				System.out.println("Operation cancelled.");
				return null;
			}
			return typeName;
		}
	}

	private static int getExerciseTypeIndex() { // Method to get the index of the exercise type to manipulate

		System.out.println("Enter the number of the exercise type that you want to manipulate its exercises:");
		System.out.println("Or enter 0 to end the program");
		for (int i = 1; i <= exerciseTypes.size(); i++) {
			System.out.println(i + ". " + exerciseTypes.get(i - 1));
		}
		while (true) {
			try {
				int input = scanner.nextInt();
				scanner.nextLine();
				if (input == 0) {
					System.out.println("Operation cancelled.");
					return -1;
				} else if (input < 1 || input > exerciseTypes.size()) {
					System.err.println("<Number is not within the range>");
				} else {
					return input - 1;
				}
			} catch (InputMismatchException e) {
				System.err.println("<Just enter an integer>");
				scanner.next();
			}
		}
	}

	private static int getOperation() { // Method to get the operation to perform

		System.out.println("Enter the number or the name of the operation:");
		System.out.println("Or enter 0 to end the program");
		String[] operations = { "Add exercise", "Delete exercise", "Display information", "Go back" };
		for (int i = 1; i <= operations.length; i++) {
			System.out.println(i + ". " + operations[i - 1]);
		}
		while (true) {
			try {
				int input = scanner.nextInt();
				scanner.nextLine();
				if (input == 0) {
					System.out.println("Operation cancelled.");
					return -1;
				} else if (input < 1 || input > operations.length) {
					System.err.println("<Number is not within the range>");
				} else {
					return input;
				}
			} catch (InputMismatchException e) {
				String exerciseAlternatName = scanner.nextLine();
				for (int i = 0; i < operations.length; i++) {
					if (exerciseAlternatName.equals(operations[i])) {
						return i + 1;
					}
				}
				System.err.println("<Just enter an integer>");
			}
		}
	}
	// Method to handle the chosen operation

	private static void handleOperation(int exerciseTypeIndex, int operation) {
		switch (operation) {
		case 1:
			addExercise(exerciseTypeIndex);
			break;
		case 2:
			deleteExercise(exerciseTypeIndex);
			break;
		case 3:
			showInfo(exerciseTypeIndex);
			break;
		default:
			System.err.println("<Invalid operation>");
		}
	}
	// Method to add an exercise to the chosen exercise type

	private static void addExercise(int exerciseTypeIndex) {
		System.out.println("Enter the name of the exercise or enter 0 to go back: ");
		String exercise = scanner.nextLine();
		if (!exercise.equals("0")) {
			exercises.get(exerciseTypeIndex).add(exercise);
		}
	}
	// Method to delete an exercise from the chosen exercise type

	private static void deleteExercise(int exerciseTypeIndex) {
		while (true) {
			System.out.println("Enter the number of the exercise that you want to delete or enter 0 to go back: ");
			showInfo(exerciseTypeIndex);
			try {
				int index = scanner.nextInt();
				scanner.nextLine();
				if (index == 0) {
					System.out.println("Operation cancelled.");
					return;
				} else if (index < 1 || index > exercises.get(exerciseTypeIndex).size()) {
					System.err.println("<Number is not within the range>");
				} else {
					exercises.get(exerciseTypeIndex).remove(index - 1);
					return;
				}
			} catch (InputMismatchException e) {
				System.err.println("<Just enter an integer>");
				scanner.next();
			}
		}
	}
	// Method to show the exercises for the chosen exercise type

	private static void showInfo(int exerciseTypeIndex) {
		System.out.println("####################################");
		for (int i = 1; i <= exercises.get(exerciseTypeIndex).size(); i++) {
			System.out.println(i + ". " + exercises.get(exerciseTypeIndex).get(i - 1));
		}
		System.out.println("####################################");
	}
}
