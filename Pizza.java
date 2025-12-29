package dominosProject;

public class Pizza implements FastFood {
	
	String name;
	double price;
	String type;
	
	Pizza(String name , double price , String type){
		this.name=name;
		this.price=price;
		this.type=type;
	}
	
	public void eat() {
		System.out.println("Eat Pizza");
	}
	
	

}
