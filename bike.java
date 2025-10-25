class bike
{
	String name;
	int price;
	String color;
	int YOF;
	static String brand="bajaj";
	
	public bike (String a,int b,String c,int d)
	{
		name=a;
		price=b;
		color=c;
		YOF=d;
	}
}

class mainofbike
{
	public static void main(String[]args)
	{
		bike b1=new bike("ns200",17000,"Black",2025);
		System.out.println("-----------------------------------");
		System.out.println("Name = "+b1.name);
		System.out.println("Price = "+b1.price);
		System.out.println("color = "+b1.color);
		System.out.println("Year of manifacturing = "+b1.YOF);
		System.out.println("Brand = "+(bike.brand));
		System.out.println("-----------------------------------");
		
			bike b2=new bike("Rs200",200000,"Yellow",2025);
		System.out.println("Name = "+b2.name);
		System.out.println("Price = "+b2.price);
		System.out.println("color = "+b2.color);
		System.out.println("Year of manifacturing = "+b2.YOF);
		System.out.println("Brand = "+(bike.brand));
		System.out.println("-----------------------------------");
		
			bike b3=new bike("CD100",90000,"blue",2023);
		System.out.println("Name = "+b2.name);
		System.out.println("Price = "+b2.price);
		System.out.println("color = "+b2.color);
		System.out.println("Year of manifacturing = "+b2.YOF);
		System.out.println("Brand = "+(bike.brand));
		System.out.println("-----------------------------------");
		
			bike b4=new bike("Platina",120000,"Black",2024);
		System.out.println("Name = "+b4.name);
		System.out.println("Price = "+b4.price);
		System.out.println("color = "+b4.color);
		System.out.println("Year of manifacturing = "+b4.YOF);
		System.out.println("Brand = "+(bike.brand));
		System.out.println("-----------------------------------");
		
		
			bike b5=new bike("pulser",150000,"red",2025);
		System.out.println("Name = "+b5.name);
		System.out.println("Price = "+b5.price);
		System.out.println("color = "+b5.color);
		System.out.println("Year of manifacturing = "+b5.YOF);
		System.out.println("Brand = "+(bike.brand));
		System.out.println("-----------------------------------");
		
			bike b6=new bike("N160",180000,"Black",2025);
		System.out.println("Name = "+b6.name);
		System.out.println("Price = "+b6.price);
		System.out.println("color = "+b6.color);
		System.out.println("Year of manifacturing = "+b6.YOF);
		System.out.println("Brand = "+(bike.brand));
		
		
		
	}
}