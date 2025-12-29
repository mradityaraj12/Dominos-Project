package dominosProject;

import java.util.Scanner;

public class DominosDriver {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Dominos d = new Dominos();
		char c;
		do {
			d.placedOrder();
		      System.out.println("Press Y/y to Continue...");
		      c = sc.next().charAt(0);
		}while(c == 'Y' || c == 'y');
	}
}
