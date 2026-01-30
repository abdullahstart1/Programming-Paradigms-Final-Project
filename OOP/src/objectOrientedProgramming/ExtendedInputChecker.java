package objectOrientedProgramming;

import java.util.ArrayList;
import java.util.InputMismatchException;

public class ExtendedInputChecker extends InputChecker {
	// List to store exercise types and operators for operations
	private ArrayList<String> list;
	private String text3;
	private String[] operators = { "Add exercise", "Delete exercise", "Display information", "Go back" };
	int input;

	// Validates the exercise type input within a specified range.
	public boolean isValidExercise(boolean enterHere, String text1, int startRange, ArrayList<ExercisesType> list) {
		flag1 = false;
		while (flag1 == false) {
			flag1 = false;
			System.out.println(text1);
			System.out.println("Or enter 0 to end program");
			for (int i = 1; i <= list.size(); i++) {
				System.out.println(i + ". " + list.get(i - 1).getExerciseTypeName());
			}
			if (enterHere == true)
				System.out.println("Enter here:");
			flag1 = true;
			try {
				input = scanner.nextInt();
				scanner.nextLine();
				if (input == 0) {
					System.out.println("Operation cancelled.");
					return false;
				} else if (input < startRange || input > list.size()) {
					System.err.println("<Number is not within the range>");
					flag1 = false;
				}
			} catch (InputMismatchException e) {
				System.err.println("<Just enter an integer>");
				scanner.next();
				flag1 = false;
			}
		}
		return true;
	}

	// Validates the operation input by the user.
	public int isValidOperation(boolean enterHere, String text1) {
		flag1 = false;
		while (flag1 == false) {
			System.out.println(text1);
			System.out.println("Or enter 0 to end program");
			// Display available operations
			for (int i = 1; i <= operators.length; i++) {
				System.out.println(i + ". " + operators[i - 1]);
			}
			if (enterHere == true)
				System.out.println("Enter here:");
			flag1 = true;
			try {
				input = scanner.nextInt();
				scanner.nextLine();
				if (input == 0) {
					System.out.println("Operation cancelled.");
					return -1;
				} else if (input < 0 || input > operators.length) {
					System.err.println("<Number is not within the range>");
					flag1 = false;
				}
			} catch (InputMismatchException e) { // Handle alternate input as string

				String exerciseAlternatName = scanner.nextLine();
				for (int i = 0; i < operators.length; i++) {
					if (exerciseAlternatName.equals(operators[i])) {
						input = i + 1;
						return input;
					}
				}
				System.err.println("<Just enter an integer>");
				flag1 = false;

			}
		}
		return -2;
	}

}
