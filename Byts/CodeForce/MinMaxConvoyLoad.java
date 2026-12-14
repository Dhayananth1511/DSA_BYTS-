import java.util.*;

public class MinMaxConvoyLoad {

    static int f(long cap, int mc, long[] w) {
        int t = 1;
        int cnt = 0;
        long sum = 0;

        for (int i = 0; i < w.length; i++) {

            
            if (w[i] > cap) {
                return Integer.MAX_VALUE;
            }

            
            if (sum + w[i] > cap || cnt == mc) {
                t++;
                sum = 0;
                cnt = 0;
            }

            sum += w[i];
            cnt++;
        }

        return t;
    }

    public static long MinMaxConvoyLoad(
            int n, int k, long e, int mc, long[] w) {

        long lo = 0;
        long hi = 0;

        for (long a : w) {
            hi += a;
            lo = Math.max(lo, a);
        }

        
        while (lo <= hi) {

            long mid = lo + (hi - lo) / 2;

            long capacity = mid - e;

            int req_trucks;

            if (capacity < 0) {
                req_trucks = Integer.MAX_VALUE;
            } else {
                req_trucks = f(capacity, mc, w);
            }

            if (req_trucks <= k) {
                
                hi = mid - 1;
            } else {
                
                lo = mid + 1;
            }
        }

        return lo;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        long e = sc.nextLong();
        int mc = sc.nextInt();

        long[] w = new long[n];

        for (int i = 0; i < n; i++) {
            w[i] = sc.nextLong();
        }

        System.out.println(
            MinMaxConvoyLoad(n, k, e, mc, w)
        );
    }
}