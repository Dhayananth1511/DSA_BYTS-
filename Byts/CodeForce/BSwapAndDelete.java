import java.util.*;

public class BSwapAndDelete
{
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        int tst= sc.nextInt();
        for(int i=0;i<tst; i++)
        {
            String s= sc.next();
            int ones=0;
            int zeros=0;
            for(int j=0; j<s.length(); j++)
            {
                if(s.charAt(j)=='1')
                {
                    ones++;
                }
                else
                {
                    zeros++;
                }
            }

            for(int k=0; k<s.length(); k++)
            {
                if(s.charAt(k)=='1')
                {
                    if(zeros>0)
                    {
                        zeros--;
                    }
                    else{
                        break;
                    }
                }
                else
                {
                    if(ones>0)
                    {
                        ones--;
                    }
                    else{
                        break;
                    }
                }
            }

            System.out.println((zeros+ones));

        }

    }

}