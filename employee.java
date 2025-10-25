class employee
{
    
    
       String name;
       int age;
       int salary;
       static String cname="TCS";
	  
	  public employee (String a,int b,int c)

       {
        name=a;
        age=b;
        salary=c;

       }
    
}

class mainemployee
{
    public static void main(String[]args)
    {
        employee e1=new employee("dinga",22,20000);
        System.out.println("name="+e1.name);
        System.out.println("age="+e1.age);
        System.out.println("salary="+e1.salary);
        System.out.println("company name="+(employee.cname));
		 System.out.println("---------------------");

        employee e2=new employee("junga=",25,40000);
        System.out.println("name="+e2.name);
        System.out.println("age="+e2.age);
        System.out.println("salary="+e2.salary);
        System.out.println("company name="+(employee.cname));
		 System.out.println("---------------------");

        employee e3=new employee("singa=",28,50000);
        System.out.println("name="+e3.name);
        System.out.println("age="+e3.age);
        System.out.println("salaey="+e3.salary);
        System.out.println("company name="+(employee.cname));
		


    }
}