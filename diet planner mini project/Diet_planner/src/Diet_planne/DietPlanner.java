package Diet_planne;

import java.util.*;
public class DietPlanner {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
        System.out.println("===================================");
        System.out.println("     WELCOME TO DIET PLANNER");
        System.out.println("===================================");
        
		System.out.print("Enter Your Name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter Your Age: ");
		int age = sc.nextInt();
		
		System.out.print("Enter Your Weight: ");
		double weight = sc.nextDouble();
		
		System.out.print("Enter Your Height: ");
		double height = sc.nextDouble();
		
		System.out.print("Activity Level (1 - Low, 2 - Medium, 3 - High): ");
		int level = sc.nextInt();
		
		System.out.print("Enter Your Gender(M/F): ");
		char gender = sc.next().charAt(0);
		
		User user = new User(name,age,weight,height,level,gender);
		double calories = user.CalculateCalories();
		
		MealPlan.suggestMeals(calories);
		
		
	}
}
