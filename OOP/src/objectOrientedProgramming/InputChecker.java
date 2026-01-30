package objectOrientedProgramming;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class InputChecker {
    // Define range and prompt text for input validation
	private int startRange;
	private int endRange;
	private String text1;
	protected boolean flag1 = false;
	boolean enterHere;
	private ArrayList<String> list = new ArrayList<>();
	protected Scanner scanner = new Scanner(System.in);
	protected int input = 0;
    // Validates the exercise input within a specified range.
	public boolean isValidExercise(boolean enterHere, String text1, int startRange, int endRange) {
		flag1 = false;
		while (flag1 == false) {
			System.out.println(text1);
			System.out.println("Or enter 0 to end program");
			if (enterHere == true)
				System.out.println("Enter here:");
			flag1 = true;
			try {
				input = scanner.nextInt();
				scanner.nextLine();
				if (input == 0) {
					System.out.println("Operation cancelled.");
					return false;
				} else if (input < startRange || input > endRange) {
					System.err.println("<Number is not within the range>");
					flag1 = false;
				}
			} catch (InputMismatchException e) {
				scanner.next();
				flag1 = false;
			}
		}
		return true;
	}

	public int getNumberOfTargetMuscles() {
		return input;
	}

	public void setNumberOfTargetMuscles(int numberOfTargetMuscles) {
		this.input = numberOfTargetMuscles;
	}

}