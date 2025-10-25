class facebookv1
{
    public void login()
    {
        System.out.println("login done!!");
    }
    public void message()
    {
        System.out.println("message sent sucess..!!");
    }
    public void like()
    {
       System.out.println("liked...!!");
    }
    public void logout()
    {
        System.out.println("log out done..!!");
    }
}

class facebookv2 extends facebookv1
{
    public void reels()
    {
        System.out.println("reels shared sucuss...!!");
    }
    public void story()
    {
        System.out.println("story shared sucuss...!!");
    }
}

class mainoffacebook
{
    public static void main(String[]args)
    {
    facebookv1 f1=new facebookv1();
    f1.login();
    f1.message();
    f1.like();
    f1.logout();
  

    System.out.println("-------------------");

    facebookv2 f2=new facebookv2();
    f2.login();
    f2.message();
    f2.like();
    f2.logout();
    f2.reels();
    f2.story();
      }
}