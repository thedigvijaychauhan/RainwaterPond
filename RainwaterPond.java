import java.util.*;

public class RainwaterPond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int ponds = 0;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                if (sc.nextInt() == 1) ponds++;
        System.out.println(ponds);
    }
}

