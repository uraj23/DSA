package org.dsa.stack;

import java.util.Scanner;
public class StackUsingArr {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of stack");
		Stack st = new Stack(sc.nextInt());

		boolean flag = true;
		while (flag) {
			System.out.println("Enter 1 to push Ele \n Enter 2 to pop Ele \n Enter 3 to Peek Ele \n "
					+ "Enter 4 to check IsEmpty \n Enter 5 to dispaly Stack Ele \n Enter 6 to Stop");
			int choose = sc.nextInt();
			switch (choose) {
			case 1:
				System.out.println("Enter Ele to add");
				st.push(sc.nextInt());
				break;
			case 2:
				st.pop();
				break;
			case 3:
				System.out.println(st.peek());
				break;
			case 4:
				System.out.println(st.isEmpty());
				break;
			case 5:
				st.display();
				break;
			case 6:
				flag = false;
				break;
			default:
				System.out.println("Unexpected value: " + choose);
			}
		}
	}
}
