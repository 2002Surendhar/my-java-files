import java.util.Scanner;
class amazonpayment
{
    public void payment()
    {
    System.out.println("payment done via cash on devivery");
    }

    public void payment(String upi)
    {
    System.out.println("Payment done via UPI payment");
    }

    public void payment(long cardnuum,int cvv)
    {
        System.out.println("payment done via credit/debit card");

    }

    public void payment(String username,String password)
    {
        System.out.println("payment done via internet Banking");
    }
}

class mainamazonpayment
{
    public static void main(String[]args)
    {
        Scanner scn=new Scanner(System.in);
        amazonpayment ap=new amazonpayment();

        System.out.println("1.cash on delivery\n2.UPI payment\n3.cridit/debit card\n4.Internet Banking");

        System.out.println("please make a choice");

        int choice=scn.nextInt();

        switch(choice)
        {
            case 1: ap.payment();
                    break;

            case 2: System.out.println("enter your UPI passward");
                    String UPI=scn.next();
                    ap.payment(UPI);
                    break;

                    case 3: System.out.println("enter your card passward");
                    long cardnuum=scn.nextLong();
                    System.out.println("enter cvv");
                    int cvv = scn.nextInt();
                    ap.payment(cardnuum,cvv);
                    break;

                    case 4: System.out.println("enter your username");
                    String username=scn.next();
                    System.out.println("enter your password");
                    String passward=scn.next();
                    ap.payment(username);
                    ap.payment(passward);
                    break;

                    default:
                        System.out.println("invalid choice");
                

        }


    }
}