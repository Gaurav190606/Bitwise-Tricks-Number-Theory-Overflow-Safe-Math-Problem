import java.util.Scanner;

public class SingleNumberIII {
    static int[] twoUnique(int[] a) {
        int X = 0;
        for (int v : a) X ^= v;
        int diff = X & -X;
        int x = 0, y = 0;
        for (int v : a) {
            if ((v & diff) != 0) x ^= v;
            else y ^= v;
        }
        return new int[]{Math.min(x, y), Math.max(x, y)};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int[] a = new int[sc.nextInt()];
        System.out.print("Enter elements: ");
        for (int i = 0; i < a.length; i++) a[i] = sc.nextInt();
        int[] r = twoUnique(a);
        System.out.println("Two unique elements: " + r[0] + " and " + r[1]);
    }
}