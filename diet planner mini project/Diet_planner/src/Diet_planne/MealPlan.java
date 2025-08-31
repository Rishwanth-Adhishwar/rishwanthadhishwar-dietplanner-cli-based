package Diet_planne;

	public class MealPlan {
	    public static void suggestMeals(double calories) {
	        System.out.println("===================================");
	        System.out.printf("Your daily calorie need is: %.2f kcal%n", calories);
	        System.out.println("Here's a suggested meal plan:");

	        if (calories < 1800) {
	            System.out.println("Breakfast: Oats with banana & milk");
	            System.out.println("Snack: Apple and nuts");
	            System.out.println("Lunch: Rice, dal, and veggies");
	            System.out.println("Evening Snack: Yogurt and berries");
	            System.out.println("Dinner: 2 rotis, sabzi, and curd");
	        } else if (calories < 2500) {
	            System.out.println("Breakfast: Eggs, toast, and juice");
	            System.out.println("Snack: Smoothie and dry fruits");
	            System.out.println("Lunch: Chicken, rice, and salad");
	            System.out.println("Snack: Fruit or protein bar");
	            System.out.println("Dinner: Paneer, roti, and veggies");
	        } else {
	            System.out.println("Breakfast: Peanut butter toast, milk, fruits");
	            System.out.println("Snack: Sandwich and banana");
	            System.out.println("Lunch: Chicken/Fish, rice, salad, curd");
	            System.out.println("Snack: Cheese, nuts, juice");
	            System.out.println("Dinner: Paneer/Tofu, roti, veggies, soup");
	        }

	        System.out.println("===================================");
	        System.out.println("Eat smart. Stay strong. Be awesome! ");
	    }

}
