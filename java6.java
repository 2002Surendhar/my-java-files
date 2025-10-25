import java.util.Scanner;
class trainsearch
{
    public void search(int trainno)
    {
        System.out.println("train searching successful via train name");
    }
    public void search(String trainname)
    {
        System.out.println("train searching successful via train name");
    }
}

class mainoftrainsearch
{
    public static void main(String[]args)
    {
        Scanner scn=new Scanner(System.in);
        trainsearch ts=new trainsearch();
        System.out.println("1.Train number\n2.Train name");
        System.out.println("please make a choice");
        int choice=scn.nextInt();
        switch (choice)
        {
            case 1: System.out.println("Enter your train number");
            int trainno=scn.nextInt();
            ts.search(trainno);
            break;

             case 2: System.out.println("Enter your train name");
            String trainname=scn.next();
            ts.search(trainname);
            break;

            
        }

    }
}