package edu.monmouth.lab2;

import java.util.ArrayList;
import java.util.Arrays;

public class Lab2 {
	private static final int FIRST_CAPACITY = 10;
	private static final int SECOND_CAPACITY = 5;
	private static final int STUDENT_CAPACITY = 5;
	private static final int FILL_VALUE = 900;

	public static void main(String[] args) {
		int[] first = new int[FIRST_CAPACITY];
		Arrays.fill(first, FILL_VALUE);

		for (int i = 0; i < first.length; i++) {
			first[i] += i;
		}

		int[] second = Arrays.copyOf(first, SECOND_CAPACITY);
		System.out.println("Second array: " + Arrays.toString(second));

		ArrayList<Integer> intList = new ArrayList<>();
		for (int value : first) {
			intList.add(value);
		}

		for (Integer value : intList) {
			System.out.println(value);
		}

		int smallest = intList.get(0);
		for (Integer value : intList) {
			if (value < smallest) {
				smallest = value;
			}
		}
		System.out.println("Smallest value in intList: " + smallest);

		Student student1 = new Student("Mariam", 19);
		System.out.println(student1.toString());

		Student student2 = new Student("Kemo", 20);
		System.out.println(student2.toString());

		Student student3 = new Student("Mena", 18);
		System.out.println(student3.toString());

		Student student4 = new Student("Rasha", 21);
		System.out.println(student4.toString());

		Student student5 = new Student("Chris", 22);
		System.out.println(student5.toString());

		Student[] students = new Student[STUDENT_CAPACITY];
		students[0] = student1;
		students[1] = student2;
		students[2] = student3;
		students[3] = student4;
		students[4] = student5;

		System.out.println("Students array: " + Arrays.toString(students));

		for (Student student : students) {
			System.out.println(student);
		}

		ArrayList<Student> studentList = new ArrayList<Student>();
		studentList.add(student1);
		studentList.add(student2);
		studentList.add(student3);
		studentList.add(student4);
		studentList.add(student5);

		System.out.println("Number of students in ArrayList: " + studentList.size());

		Student oldestStudent = studentList.get(0);
		for (Student student : studentList) {
			if (student.getAge() > oldestStudent.getAge()) {
				oldestStudent = student;
			}
		}
		System.out.println("Student with greatest age: " + oldestStudent);
	}
}
