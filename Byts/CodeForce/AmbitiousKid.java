import java.util.*;
public class AmbitiousKid {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int min=Integer.MAX_VALUE;
            int t=sc.nextInt();
            for(int i=0;i<t;i++)
            {
                int n=sc.nextInt();
                if(min>Math.abs(n))
                {
                    min=Math.abs(n);
                }
            }
            System.out.println(min);
        }
    }
}