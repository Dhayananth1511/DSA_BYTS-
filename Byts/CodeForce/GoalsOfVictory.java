import java.util.*;

public class GoalsOfVictory {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n=sc.nextInt();
            int ans[]= new int[n];
            for(int i=0;i<n;i++)
            {
                int t=sc.nextInt();
                int sum=0;
                for(int j=0;j<t-1;j++)
                {
                    int a=sc.nextInt();
                    sum+=a;
                    
                }
                ans[i]=-sum;
                
            }
      for(int i=0;i<n;i++)
      {
            System.out.println(ans[i]);
      }
        }
    }

}