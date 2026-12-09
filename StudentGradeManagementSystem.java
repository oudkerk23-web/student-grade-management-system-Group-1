package StudentGradeManagementSystem;

import java.util.Scanner;

/*
 * Student Grade Management System
 * Group 1
 * Members:
 * Daniel Oudkerk
 * Thuy Tien Dao
 * Cameron Patterson
 * Omar Reyes
 */

public class StudentGradeManagementSystem {
	
	static final int MAX_STUDENTS = 50;					// Max student amount
    static String[] names = new String[MAX_STUDENTS];   // array 1 → student names
    static int[] grades = new int[MAX_STUDENTS];        // array 2 → student grades
    static int count = 0;                               // students currently stored
    static Scanner input = new Scanner(System.in);

	public static void main(String[] args) {
		 System.out.println("Welcome please type the number for one of the following options \n");
	        int choice;
	        do {
	            printMenu();
	            choice = readChoice();
	            switch (choice) {
	                case 1: addStudent(); break;
	                case 2: displayAll(); break;
	                case 3: 
	                	System.out.println("Please enter the name of a student: ");
	                	String gradeString = findGrade();
	                	System.out.println(gradeString);
	                	break;
	                case 4: showAverage(); break;
	                case 5: showHighestLowest(); break;
	                case 6: System.out.println("Goodbye!"); break;
	                default: System.out.println("\nInvalid choice! Please enter a number between 1 and 6.");
	            }
	            System.out.println();
	        } while (choice != 6);
		}

	//Method to show the selection menu
	
	public static void printMenu() {
        System.out.println("1. Add Student and Grade");
        System.out.println("2. Display All Students and Grades");
        System.out.println("3. Find a Student's Grade");
        System.out.println("4. Calculate Class Average");
        System.out.println("5. Find Highest and Lowest Grades");
        System.out.println("6. Exit");
    }
	
	//Method to read the choices
	
	public static int readChoice() {
		int choice;
		while (true) {
			
		System.out.print("\nPlease enter a number for one of the following options: ");
        
		if (input.hasNextInt()) {
			
		choice = input.nextInt();
        input.nextLine();     
        // consume the new line left by nextInt()
        if (choice >=1 && choice <=6) {
        
        return choice;
        } else {
        	System.out.println ("Invalid choice! Please enter a number between 1 and 6.");
        }
		} else {
			System.out.println("Invalid input! Please enter a number.");
			input.nextLine();
		}
    }
	
	public static void addStudent() { 
		/* TODO Method to Allow users to enter a student name and the corresponding grade.
		Store student information using parallel 1D arrays:
		One array for student names
		One array for student grades (option 1)*/ 
		if (count >= MAX_STUDENTS) {
			System.out.println("The student list is full!");
			return;
		}
		String name;
		while(true) {
		System.out.print("Enter student name: ");
		name = input.nextLine().trim();
		
		if (name.isEmpty()) {
			System.out.println("Invalid name! Please enter a student name.");
		} else {
			break;
		}
		}
		int grade;
		while (true) {
		System.out.print("Enter student grade: ");
		if (input.hasNextInt()) {
		grade = input.nextInt();
		input.nextLine();
		
		if (grade >= 0 && grade <=100) {
			break;
		} else {
			System.out.println("Invalid grade! Please enter a value between 0 and 100.");
			
		}
		} else {
			System.out.println("Invalid input! Please enter a number.");
			input.nextLine();
		}
		}
		
		names[count] = name;
		grades[count] = grade;
		count++;
		System.out.println("Student added successfully");
		
	}
	
	public static void displayAll() { 
	// TODO Method to display all students in the system (option 2)
		for (int i = 0; i < MAX_STUDENTS - 1; i++) {
			System.out.print(names[i] + ", ");
		}
		System.out.print(names[MAX_STUDENTS]);
	}
	public static String findGrade(String name) { 
	// TODO Method to Allow users to search for a student’s grade by entering the student’s name. (option 3) 
		var input = new Scanner(System.in);
		var gradeIndex = -1;
		
		for (int i = 0; i < MAX_STUDENTS; i++) {
			if (names[i] == name) {
				gradeIndex = i;
			}
		}
		
		if (gradeIndex == -1) {
			return("There is no student with that name.");
		} else {
			return(String.valueOf(grades[gradeIndex]));
		}
		
	}
	public static void showAverage() { 
	// TODO Method to Compute and display the average grade of all students currently stored. (option 4) 
		if (count == 0) {
			System.out.println("No students have been added yet.");
			return;
		}
		
		int total = 0;
		for (int i = 0; i < count; i++) {
			total += grades[i];
		}
		double average = (double) total/ count;
		System.out.printf("Class average: %.2f%n", average);
		
	}
	public static void showHighestLowest() { 
	//TODO Method to Identify and display: The student with the highest grade & The student with the lowest grades (option 5) 
	}
	
}
