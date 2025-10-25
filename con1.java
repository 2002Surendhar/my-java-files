class employee
{
    
    
       String name;
       int age;
       int salary;
       static String cname="TCS";

       {
        name=a;
        age=b;
        salary=d;

       }
    
}

class mainemployee
{
    public static void main(String[]args)
    {
        employee e1=new employee("dinga",22,20000);
        System.out.println(e1.name);
        System.out.println(e1.age);
        System.out.println(e1.salary);
        System.out.println(employee.cname);

        employee e2=new employee("junga",25,40000);
        System.out.println(e2.name);
        System.out.println(e2.age);
        System.out.println(e2.salary);
        System.out.println(employee.cname);

        employee e3=new employee("singa",28,50000);
        System.out.println(e2.name);
        System.out.println(e2.age);
        System.out.println(e2.salary);
        System.out.println(employee.cname);


    }
}