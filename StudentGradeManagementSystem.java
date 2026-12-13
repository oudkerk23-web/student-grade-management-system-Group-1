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
		 System.out.println("Welcome to Student Grade Management System \n");
	        int choice;
	        do {
	            printMenu();
	            choice = readChoice();
	            switch (choice) {
	                case 1: addStudent(); break;
	                case 2: displayAll(); break;
	                case 3: 
	                	System.out.print("Please enter the name of a student: ");
	                	String name = input.nextLine().trim();
	                	String gradeString = findGrade(name);
	                	System.out.println(gradeString);
	                	break;
	                case 4: showAverage(); break;
	                case 5: showHighestLowest(); break;
	                case 6: System.out.print("Goodbye!"); break;
	                default: System.out.println("Invalid choice! Please enter a number between 1 and 6.");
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
		System.out.print("\nPlease enter your choice (1-6): ");
		String line = input.nextLine().trim();  	// read the whole line as text
		System.out.println("");
		if (line.length() == 1) {                   // the menu only has one digit option
			char ch = line.charAt(0);              
			if (ch >= '1' && ch <= '6') {           
				return Integer.parseInt(line);      
			}
		}
    	return -1;                                  
	}
	public static void addStudent() { 
		/* Option 1: Allow users to enter a student name and the corresponding grade.
		Stores student information using parallel 1D arrays*/ 
		if (count >= MAX_STUDENTS) {
			System.out.println("The student list is full!");
			return;
		}

		String name;
		while(true) {
			System.out.print("Enter student name: ");
			name = input.nextLine().trim();
			System.out.println("");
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
				System.out.println("");
			
				if (grade >= 0 && grade <=100) {
					break;
				} 
				
				else {
					System.out.println("Invalid grade! Please enter a value between 0 and 100.");
					
				}
			} 
			
			else {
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
	// Option 2: Displays all students in the system
	    if (count == 0) {
            System.out.println("No students have been added yet.");
            return;
        }
        
		System.out.println("List of Students and Grades:");
		
        for (int i = 0; i < count; i++) {
            System.out.println(names[i] + " - " + grades[i]);
        }
    }
	
	public static String findGrade(String name) { 
	// Option 3: Allow users to search for a student’s grade by entering the student’s name.
		name = name.trim();
        for (int i = 0; i < count; i++) {
            if (names[i].equalsIgnoreCase(name)) { 
                return names[i] + "'s Grade: " + grades[i];
            }
        }
        return "There is no student with that name.";
    }

	public static void showAverage() { 
	// Option 4: Compute and display the average grade of all students currently stored.
		if (count == 0) {
			System.out.println("No students have been added yet.");
			return;
		}
		
		int total = 0;
		for (int i = 0; i < count; i++) {
			total += grades[i];
		}
		double average = (double) total/ count;
		System.out.printf("Class Average: %.1f%n", average);
		
	}
	public static void showHighestLowest() { 
	// Option 5: Identify and display: The student with the highest grade & The student with the lowest grades
		if (count == 0) {
			System.out.println("No students have been added yet.");
			return;
		}
		
		int highIndex = 0;
		int lowIndex = 0;
		
		for (int i = 1; i < count; i++) {
			if (grades[i] > grades[highIndex]) {
				highIndex = i;
			}
			if (grades[i] < grades[lowIndex]) {
				lowIndex = i;
			}
		}
		
		System.out.println("Highest Grade: " + names[highIndex] + " - " + grades[highIndex]);
		System.out.println("Lowest Grade: " + names[lowIndex] + " - " + grades[lowIndex]);
		
	}
	
}
