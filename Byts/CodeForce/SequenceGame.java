import java.util.*;  
public class SequenceGame {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t=sc.nextInt();
            while(t-->0)
            {
                List<Integer> list= new ArrayList<>();
                int n=sc.nextInt();
                int prev=0;
                for(int i=0;i<n;i++)
                {
                    int a=sc.nextInt();
                    
                    list.add(a);
                    if(i>0 && prev>a )
                    {
                        list.add(a);
                    }
                    prev=a;
                    
                    
                    
                }
                 System.out.println(list.size());
                 for(int i=0;i<list.size();i++)
                 {
                     System.out.print(list.get(i)+" ");
                 }
                 System.out.println();
            }
            
        }
       

    }
}
