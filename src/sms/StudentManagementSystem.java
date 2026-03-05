package sms;

import java.util.Scanner;

public class StudentManagementSystem {

	public static void main(String[] args) {
		DbTable.createTables(); // create tables at startup

		StudentManager studentManager = new StudentManager();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("---- Student Management System ----");
			System.out.println("1. Add Student");
			System.out.println("2. Search Student by roll no");
			System.out.println("3. Add/Update Grade");
			System.out.println("4. Remove Student");
			System.out.println("5. List all students");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				System.out.print("Enter roll number: ");
				int rollNumber = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter name: ");
				String name = sc.nextLine();

				studentManager.addStudent(rollNumber, name);
				break;

			case 2:
				System.out.print("Enter roll number to search: ");
				rollNumber = sc.nextInt();
				sc.nextLine();

				studentManager.searchStudent(rollNumber);
				break;

			case 3:
				System.out.print("Enter roll number: ");
				rollNumber = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter course: ");
				String course = sc.nextLine();

				System.out.print("Enter marks: ");
				double marks = sc.nextDouble();
				sc.nextLine();

				studentManager.updateGrade(rollNumber, course, marks);
				break;

			case 4:
				System.out.print("Enter roll number: ");
				rollNumber = sc.nextInt();
				sc.nextLine();

				studentManager.removeStudent(rollNumber);
				break;

			case 5:
				studentManager.listAllStudents();
				break;

			case 6:
				System.out.println("Program exited. Byee");
				sc.close();
				return;

			default:
				System.out.println("Invalid choice. Try again.");
			}
		}
	}
}
