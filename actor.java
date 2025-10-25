class actor
{
    
    
       String name;
       int age;
       int nom;
       int noh;
	   int nof;
	  
	  public actor (String a,int b,int c,int d,int e)

       {
        name=a;
        age=b;
        nom=c;
        noh=d;
		nof=e;
		

       }
    
}

class mainofactor
{
    public static void main(String[]args)
    {
        actor a1=new actor("vijay",60,100,50,50);
		 System.out.println("---------------------");
        System.out.println("name ="+a1.name);
        System.out.println("age ="+a1.age);
        System.out.println("number of movies ="+a1.nom);
        System.out.println("number of hit ="+a1.noh);
		System.out.println("number of flop ="+a1.nof);
		 System.out.println("---------------------");
		 
		  actor a2=new actor("ajith",63,80,40,40);
        System.out.println("name ="+a2.name);
        System.out.println("age ="+a2.age);
        System.out.println("number of movies ="+a2.nom);
        System.out.println("number of hits ="+a2.noh);
		System.out.println("number of flop ="+a2.nof);
		 System.out.println("---------------------");
		 
		  actor a3=new actor("rajini",70,200,150,50);
        System.out.println("name ="+a3.name);
        System.out.println("age ="+a3.age);
        System.out.println("number of movies ="+a3.nom);
        System.out.println("number of hits ="+a3.noh);
		System.out.println("number of flop ="+a3.nof);
		 System.out.println("---------------------");

         actor a4=new actor("kamal",70,400,350,50);
        System.out.println("name ="+a4.name);
        System.out.println("age ="+a4.age);
        System.out.println("number of movies ="+a4.nom);
        System.out.println("number of hits ="+a4.noh);
		System.out.println("number of flop ="+a4.nof);
		 System.out.println("---------------------");
		 
		 
		 actor a5=new actor("suriya",50,120,100,20);
        System.out.println("name ="+a5.name);
        System.out.println("age ="+a5.age);
        System.out.println("number of movies ="+a5.nom);
        System.out.println("number of hits ="+a5.noh);
		System.out.println("number of flop ="+a5.nof);
		 System.out.println("---------------------");
		 
		 
		
		


      


    }
}