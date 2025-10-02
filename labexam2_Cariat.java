package labexam2;



import java.util.ArrayList;

import java.util.Collections;

import java.util.List;

import java.util.PriorityQueue;

import java.util.Scanner;

  class Patient implements Comparable<Patient> {

 

 private String name;

 private int priority;

 private String condition;

 private String arrivalTime;

 

 public Patient(String name, int priority, String condition, String arrivalTime) {

 this.name = name;

 this.priority = priority;

 this.condition = condition;

 this.arrivalTime = arrivalTime;

 }

 

 public String getName() {

 return name;

 }

 public int getPriority() {

 return priority;

 }

 public String getCondition() {

 return condition;

 }

 public String getArrivalTime() {

 return arrivalTime;

 }

 

 public int compareTo(Patient other) {

 if (this.priority != other.priority) {

 return this.priority - other.priority;

 }

 return this.arrivalTime.compareTo(other.arrivalTime);

 }

 

 public String toString() {

 return "[P" + priority + "] " + name + " - " + condition + " (" + arrivalTime + ")";

 }

} 

class ERQueue {

 private PriorityQueue<Patient> queue = new PriorityQueue<>();

 public void arrive(String name, int priority, String condition, String time) {

 Patient p = new Patient(name, priority, condition, time);

 queue.add(p);

 }

 public void treatNext() {

 if (queue.isEmpty()) {

 System.out.println("No patients to treat.");

 } else {

 Patient next = queue.poll(); 

 System.out.println(">>> Treating patient now...");

 System.out.println("Treated: " + next);

 }

 }

 public void displayQueue() {

 System.out.println("\n=== UPDATED QUEUE ===");

 System.out.println("Patients Waiting: " + queue.size());

 List<Patient> sorted = new ArrayList<>(queue);

 Collections.sort(sorted);

 for (int i = 0; i < sorted.size(); i++) {

 System.out.println((i + 1) + ". " + sorted.get(i));

 }

 }

}

public class labexam2_Cariat {

 public static void main(String[] args) {

 Scanner sc = new Scanner(System.in);

 ERQueue er = new ERQueue();

 while (true) {

 System.out.println("\n--- Emergency Room Menu ---");

 System.out.println("1. Add new patient");

 System.out.println("2. Treat next patient");

 System.out.println("3. Display queue");

 System.out.println("4. Exit");

 System.out.print("Enter your choice: ");

 int choice = sc.nextInt();

 sc.nextLine(); // consume newline

 if (choice == 1) {

 System.out.print("Enter patient name: ");

 String name = sc.nextLine();

 System.out.print("Enter priority (1=highest, 4=lowest): ");

 int priority = sc.nextInt();

 sc.nextLine();

 System.out.print("Enter condition: ");

 String condition = sc.nextLine();

 System.out.print("Enter arrival time (hh:mm): ");

 String time = sc.nextLine();

 er.arrive(name, priority, condition, time);

 System.out.println("Patient added successfully!");

 } else if (choice == 2) {

 er.treatNext();

 } else if (choice == 3) {

 er.displayQueue();

 } else if (choice == 4) {

 System.out.println("Exiting... Goodbye!");

 break;

 } else {

 System.out.println("Invalid choice, try again.");

 }

 }

 sc.close();

 }

}

