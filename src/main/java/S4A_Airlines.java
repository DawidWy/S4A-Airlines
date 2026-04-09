import java.io.*;

public class S4A_Airlines {
    static class FastScanner {
        private final InputStream in = System.in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c, sign = 1, x = 0;
            while ((c = read()) <= ' ') {
                if (c == -1) return -1;
            }
            if (c == '-') {
                sign = -1;
                c = read();
            }
            while (c > ' ') {
                x = x * 10 + (c - '0');
                c = read();
            }
            return x * sign;
        }

        long nextLong() throws IOException {
            int c, sign = 1;
            long x = 0;
            while ((c = read()) <= ' ') {
                if (c == -1) return -1;
            }
            if (c == '-') {
                sign = -1;
                c = read();
            }
            while (c > ' ') {
                x = x * 10 + (c - '0');
                c = read();
            }
            return x * sign;
        }

        char nextChar() throws IOException {
            int c;
            while ((c = read()) <= ' ') {
                if (c == -1) return 0;
            }
            return (char) c;
        }
    }

    static long[] bitP;
    static long[] bitC;
    static int[] currentP;
    static long[] currentC;
    static int N;

    static void update(long[] bit, int idx, long val) {
        for (; idx <= N; idx += idx & -idx) {
            bit[idx] += val;
        }
    }

    static long query(long[] bit, int idx) {
        long res = 0;
        for (; idx > 0; idx -= idx & -idx) {
            res += bit[idx];
        }
        return res;
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner();
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        N = fs.nextInt();
        int q = fs.nextInt();
        bitP = new long[N + 1];
        bitC = new long[N + 1];
        currentP = new int[N + 1];
        currentC = new long[N + 1];
        for (int i = 1; i <= N; i++) {
            int p = fs.nextInt();
            currentP[i] = p;
            currentC[i] = 0;
            update(bitP, i, p);
        }
        while (q-- > 0) {
            char type = fs.nextChar();
            if (type == 'Q') {
                int i = fs.nextInt();
                int j = fs.nextInt();
                long t = fs.nextLong();
                long sumP = query(bitP, j) - query(bitP, i - 1);
                long sumC = query(bitC, j) - query(bitC, i - 1);
                long result = sumP * t + sumC;
                out.println(result);

            } else if (type == 'P') {
                int i = fs.nextInt();
                int newP = fs.nextInt();
                long t = fs.nextLong();
                long newC = currentC[i] + (long) (currentP[i] - newP) * t;
                update(bitP, i, (long) newP - currentP[i]);
                update(bitC, i, newC - currentC[i]);
                currentP[i] = newP;
                currentC[i] = newC;

            } else if (type == 'C') {
                int i = fs.nextInt();
                long t = fs.nextLong();
                update(bitP, i, -currentP[i]);
                update(bitC, i, -currentC[i]);
                currentP[i] = 0;
                currentC[i] = 0;

            } else if (type == 'A') {
                int i = fs.nextInt();
                int p = fs.nextInt();
                long t = fs.nextLong();
                long newC = -((long) p * t);
                update(bitP, i, (long) p - currentP[i]);
                update(bitC, i, newC - currentC[i]);
                currentP[i] = p;
                currentC[i] = newC;
            }
        }
        out.flush();
        out.close();
    }
}