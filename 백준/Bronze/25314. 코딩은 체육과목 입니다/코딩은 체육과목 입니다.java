import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = N / 4;

        for (int i = 0; i < M; i++) {
            sb.append("long ");
        }

        sb.append("int");
        
        System.out.println(sb);
    }
}