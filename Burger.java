
package dominosProject;

public class Burger  implements FastFood  {
	
	String name;
	double price;
	
	
	Burger(String name , double price ){
		this.name=name;
		this.price=price;
	}
	
	public void eat() {
		System.out.println("Eat Burger");
	}

}
