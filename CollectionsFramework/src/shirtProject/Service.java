package shirtProject;

import java.util.List;
import java.util.Scanner;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Service {
	private List<Shirt> shirts = new ArrayList<>();
	private Scanner sc = new Scanner(System.in);
	
	public void start() {
		String choice;
			do {
				options();
				System.out.println("Enter yes to continue ");
				sc.nextLine();
				choice = sc.nextLine();
			}while(choice.equalsIgnoreCase("yes"));
			System.out.println("Thank you for visiting!");
	}
	
	public void options() {
		System.out.println("Press 1 to add Shirt");
		System.out.println("Press 2 to access all Shirts");
		System.out.println("Press 3 to access Shirt by brand");
		System.out.println("Press 4 to exit");
		int choice = sc.nextInt();
		switch(choice) {
			case 1 : 
				System.out.println("Enter shirt brand");
				String uBrand = sc.nextLine();
				System.out.println("Enter shirt color");
				String uColor = sc.nextLine();
				System.out.println("Enter shirt price");
				double uPrice = sc.nextDouble();
				System.out.println("Enter shirt size");
				int uSize = sc.nextInt();
				Shirt shirt = new Shirt(uBrand, uColor, uPrice, uSize);
				addShirt(shirt);
				System.out.println("Shirt added succesfuly");
				break;
				
			case 2: 
				accessAllShirt();
				break;
				
			case 3: 
				System.out.println("Enter shirt brand");
				String brand = sc.nextLine();
				accessAllShirtByBrand(brand);
				break;
				
			case 4: 
				System.out.println("Exiting");
				System.exit(0);
				
			default :
				System.out.println("Invalid choice, Please try again");
		}
	}
	
	//Methods
	//Q. B
	public void addShirt(Shirt s) {
		shirts.add(s);
	}
	public void accessAllShirt() {
		for(Shirt s : shirts) {
			System.out.println(s);
		}
	}
	public void accessAllShirtByBrand(String brand) {
		for(Shirt s : shirts) {
			if(s.brand.equalsIgnoreCase(brand)) {
				System.out.println(s);
			}
		}
	}
	public void accessAllShirtByBrandAndSize(String brand, int size) {
		for(Shirt s : shirts) {
			if(s.brand.equalsIgnoreCase(brand) && s.size==size) {
				System.out.println(s);
			}
		}
	}
	
	public void accessAllShirtByPrice(double price) {
		for(Shirt s : shirts) {
			if(s.price<=price) {
				System.out.println(s);
			}
		}
	}
	
	public void accessAllShirtBySizeAndPrice(int size, double price) {
		for(Shirt s : shirts) {
			if(s.size==size && s.price>price) {
				System.out.println(s);
			}
		}
	}
	public void sortShirtsBySizeLowToHigh() {
	    Collections.sort(shirts, new Comparator<Shirt>() {
	        @Override
	        public int compare(Shirt s1, Shirt s2) {
	            return Integer.compare(s1.size, s2.size);
	        }
	    });
	    accessAllShirt();
	}
	public void sortShirtsBySizeHighToLow() {
	    Collections.sort(shirts, new Comparator<Shirt>() {
	        @Override
	        public int compare(Shirt s1, Shirt s2) {
	            return Integer.compare(s2.size, s1.size);
	        }
	    });
	    accessAllShirt();
	}
	public void sortShirtsByPriceLowToHigh() {
	    Collections.sort(shirts, new Comparator<Shirt>() {
	        @Override
	        public int compare(Shirt s1, Shirt s2) {
	            return Double.compare(s1.price, s2.price);
	        }
	    });
	    accessAllShirt();
	}
	public void sortShirtsByPriceHighToLow() {
	    Collections.sort(shirts, new Comparator<Shirt>() {
	        @Override
	        public int compare(Shirt s1, Shirt s2) {
	            return Double.compare(s2.price, s1.price);
	        }
	    });
	    accessAllShirt();
	}




	
	
	
	
	
}
