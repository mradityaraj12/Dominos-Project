package dominosProject;

import java.util.Scanner;

public class Dominos {
	Scanner sc = new Scanner(System.in);
	
	{
		System.out.println("======Your Order Is Process======");
	}
	
	public FastFood placedOrder() {
		System.out.println("Press 1 for Pizza : ");
		System.out.println("Press 2 for Burger : ");
		System.out.println("Press 3 for Dessert : ");
		int choice = sc.nextInt();
		sc.nextLine();
		if(choice == 1) {
			System.out.println("Yor have selected Pizza");
			System.out.println("Enter pizza Name : ");
			String name = sc.nextLine();
			System.out.println("Enter Price : ");
			double price = sc.nextDouble();
			System.out.println("Enter Type :");
		
			sc.nextLine();
			String type = sc.nextLine();
			Pizza p = new Pizza(name,price,type);
		return p;
		
			
		}else if(choice==2) {
			System.out.println(" Your have Selected Burger: ");
			System.out.println("Enter Burger name is :");
			String name = sc.nextLine();
			System.out.println("Enter Burger Price is : ");
			double price=sc.nextDouble();
	          
			String type = sc.nextLine();
			Burger b =new Burger(name,price);
		return b;	
		
		
		}
		else if(choice==3) {
			System.out.println(" You have Selected Dessert : ");
			System.out.println("Enter Dessert Name Is:");
			String name = sc.nextLine();
			System.out.println("Enter Dessert price Is :");
			double price = sc.nextDouble();
			System.out.println("Enter Dessert Type Is :");
			 sc.nextLine();

			String type = sc.nextLine();
			 Dessert d = new Dessert(name,price ,type);
			 return d;
					
		}
		else {
			System.out.println("Invalid Choice Enter ! Pls Select Form Valid Number !");
			
			return placedOrder();
		}
	
		
		
		
	}

}
