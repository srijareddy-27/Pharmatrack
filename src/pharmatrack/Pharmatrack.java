package pharmatrack;

import java.util.Scanner;

public class Pharmatrack {

	public static void main(String[] args) {
		int ch;
		Scanner sc=new Scanner(System.in);
		Inventory inventory = new Inventory();
        Prescription prescription = new Prescription();
        UndoStack undo = new UndoStack();
        ExpiryAlert alert = new ExpiryAlert();

		while(true) {
			System.out.println("Enter 1 for Add Medicine");
			System.out.println("Enter 2 for Display Medicines");
			System.out.println("Enter 3 for Search Medicine ");
			System.out.println("Enter 4 for Add Prescription");
			System.out.println("Enter 5 for Process Prescription");
			System.out.println("Enter 6 for Add Expiry Alert");
			System.out.println("Enter 7 for Show Expiry Alert");
			System.out.println("Enter 8 for  Undo Last Action");
			System.out.println("Enter  9 for exit");
			System.out.println("Enter your choice");
			ch=sc.nextInt();
			switch(ch) {
			case 1:
				System.out.println("Enter the Medicine Name");
				break;
			case 2:
				pop_ll();
				break;
			case 3:
				display_ll();
				break;
			case 4:
				peek_ll();
				break;
			case 5:
				max_stack();
				break;
			case 6:
				min_stack();
				break;
			case 7:
				sum_stack();
				break;
			case 8:
				System.exit(0);
			}
		}

	}

}
