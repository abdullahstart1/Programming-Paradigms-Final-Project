package objectOrientedProgramming;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

import javax.swing.JOptionPane;

public class Main1 {
	public static void main(String[] args) {
		// List to store different types of exercises
		ArrayList<ExercisesType> exercisesType = new ArrayList<>();
		Scanner scanner = new Scanner(System.in);
		// Input checkers to validate user input
		InputChecker checker1 = new InputChecker();
		ExtendedInputChecker checker2 = new ExtendedInputChecker();
		ExtendedInputChecker checker3 = new ExtendedInputChecker();
		// Check if the number of target muscles entered by the user is valid

		if (checker1.isValidExercise(true, "Enter the number of muscle target exercises (1-5)", 0, 5) == false) {
			return;
		}
		// Loop to get exercise types from the user

		for (int i = 0; i < checker1.getNumberOfTargetMuscles(); i++) {
			System.out.println("Enter exercise type number " + (i + 1) + " name (Upper/Lower..)");
			System.out.println("Or enter 0 to end program");
			String typeName = scanner.nextLine();
			if (typeName.equals("0")) {
				System.out.println("Operation cancelled.");
				return;
			}
			exercisesType.add(new ExercisesType(typeName));
		}

		while (true) {

			if (checker2.isValidExercise(
					true,
					"Enter The number of the exercise type that you want to manipulate its exercises : ",
					1,
					exercisesType) == false) {
				return;
			}

			int selectedTypeIndex = checker2.input - 1;

			if (selectedTypeIndex < 0 || selectedTypeIndex >= exercisesType.size()) {
				System.err.println("Invalid exercise type number!");
				continue;
			}

			while (true) {

				if (checker3.isValidOperation(true, "Enter the number or name of the operation") == -1) {
					return;
				}

				if (checker3.input == 1) {
					exercisesType.get(selectedTypeIndex).addExercise();
				}
				else if (checker3.input == 2 &&
						exercisesType.get(selectedTypeIndex).getExercises().size() > 0) {
					exercisesType.get(selectedTypeIndex).deleteExercise();
				}
				else if (checker3.input == 3) {
					exercisesType.get(selectedTypeIndex).showInfo();
				}
				else if (checker3.input == 4) {
					break; // ⬅ go back to choose exercise type
				}
				else if (checker3.input == 2 &&
						exercisesType.get(selectedTypeIndex).getExercises().size() <= 0) {
					System.err.println("<Not possible to delete>");
				}
			}
		}


	}

}
