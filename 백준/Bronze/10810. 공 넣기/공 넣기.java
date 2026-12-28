import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static int N, M;
    static int I, J, K;
    static int[] answer;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        answer = new int[N];

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            I = Integer.parseInt(st.nextToken());
            J = Integer.parseInt(st.nextToken());
            K = Integer.parseInt(st.nextToken());
            for (int j = I - 1; j < J; j++) {
                answer[j] = K;
            }
        }

        for (int x : answer) {
            bw.write(x + " ");
        }

        bw.close();
        br.close();
    }
}