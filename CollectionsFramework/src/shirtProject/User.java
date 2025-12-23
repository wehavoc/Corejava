package shirtProject;

public class User {
	public static void main(String[] args) {
		Service service = new Service();
		service.addShirt(new Shirt("Arrow", "White", 2400, 40));
		service.addShirt(new Shirt("Polo", "Black", 3200, 42));
		service.addShirt(new Shirt("Louis Phillipe", "Blue", 2800, 38));
		service.addShirt(new Shirt("Van Heusen", "Grey", 2600, 40));
		service.addShirt(new Shirt("Park Avenue", "Brown", 3000, 42));
		service.addShirt(new Shirt("Allen Solly", "Red", 2200, 38));
		service.addShirt(new Shirt("Peter England", "Green", 2500, 40));
		service.addShirt(new Shirt("Raymond", "Navy Blue", 2700, 42));
		service.addShirt(new Shirt("H&M", "Pink", 2300, 38));
		service.addShirt(new Shirt("Zara", "Purple", 2900, 40));
		service.addShirt(new Shirt("UCB", "Orange", 3100, 42));
		service.addShirt(new Shirt("Jack & Jones", "Cyan", 2400, 38));
		service.addShirt(new Shirt("Levi's", "Magenta", 2600, 40));
		
		System.out.println();
	}
}
