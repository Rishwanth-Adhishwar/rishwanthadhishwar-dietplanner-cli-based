package Diet_planne;

public class User {
	
	String name;
	int age;
	double weight;
	double height;
	int level;
	char gender;
	
	public User(String name,int age,double weight,double height,int level,char gender) {
		this.name = name;
		this.age = age;
		this.weight = weight;
		this.height = height;
		this.level = level;
		this.gender = Character.toUpperCase(gender);
	}
	
	public double CalculateCalories()
	{
		double bmr = 0;
		
		if(gender=='M')
		{
			bmr=(10*weight)+(6.25*height)-(5*age)+5;
		}
		
		else if(gender=='F')
		{
			bmr=(10*weight)+(6.25*height)-(5*age)-161;
		}
		else
		{
			System.out.println("Invalid Gender !");
		}
		
		if(level==1)
		{
			return bmr*1.2;
		}
		else
		{
			return bmr*1.5;
		}
	}

}
