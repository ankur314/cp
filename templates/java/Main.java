import java.io.*;
import java.util.*;

class Main {

    static FastScanner fs;
    static PrintWriter out = new PrintWriter(System.out);
    static final boolean LOCAL = System.getProperty("ONLINE_JUDGE") == null;

    public static void main(String[] args) throws Exception {
        if (LOCAL) {
            fs = new FastScanner(new FileInputStream("input.txt"));
        } else {
            fs = new FastScanner(System.in);
        }
        int t = 1;
        // t = fs.nextInt();
        while (t-- > 0) {
            solve();
        }
        out.flush();
    }

    static void solve() {

    }

    static class FastScanner {
        BufferedReader br;
        StringTokenizer st;

        FastScanner(InputStream is) {
            br = new BufferedReader(new InputStreamReader(is));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    return null;
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }
    }
}