//single leavel inheridence
class father
{
    String fname="Mr.Bean";
    String occupation="Actor";

    public void displayfatherInfo()
    {
        System.out.println("Father name :"+ fname);
        System.out.println("occupation :"+ occupation);
    }
}

class son extends father
{
    
    String Sname = "Mr jr bean";
    String occupation="Engineer";

    public void displaysonInfo()
    {
       System.out.println("Son name :"+Sname);
       System.out.println("occupation :"+occupation);
       System.out.println("--------------------------------");
    }
}

class mainhome
{
    public static void main(String[]args)
    {
        father f=new father();
        f.displayfatherInfo();
         System.out.println("--------------------------------");

        son s=new son();
        s.displaysonInfo();
         System.out.println("--------------------------------");
        
        
        s.displaysonInfo();
        f.displayfatherInfo();
    }
}