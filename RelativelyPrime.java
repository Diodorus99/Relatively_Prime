public class RelativelyPrime
{
  public static void main(String[] args)
  {
    int n = Integer.parseInt(args[0]);
    String startRow = "  ";
    for (int t=1; t<=n; t++) {
      startRow += t+" " ;
    }
    System.out.println(startRow);
    for (int i=1; i<=n; i++)
    {
      String answer = "";  
      for(int j = 1; j<=n; j++)
      {  
        int a = i;
        int b = j;  
        while(a!=b)
        {
          if (b>a) {b=Math.abs(b-a);}
          else {a=Math.abs(b-a);}
        }
        if (a==1) {answer=answer +"* ";}
        else {answer=answer + "  ";}
      } 
      System.out.println(i+" "+answer);
    }
  }
}
