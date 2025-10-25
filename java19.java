//WAPTD ALL THE ODD NUMBERS BETWEEN 101 TO 121 IN THE REVERSE ORDER
public class java19 {
    
    public static void main(String[]args)
    {
      int i=121;
      while(i>=101)
      {
        if (i%2!=0)
        {
            System.out.println(i);
        }
        i--;
      }
    }
}
