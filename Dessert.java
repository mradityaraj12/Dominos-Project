 package dominosProject;

public class Dessert  implements FastFood   {
	
	String name;
	double price;
	String type;
	
	
	Dessert(String name , double price, String type ){
		this.name=name;
		this.price=price;
		this.type=type;
		
	}
	
	public void eat() {
		System.out.println("Eat Dessert");
	}

}
