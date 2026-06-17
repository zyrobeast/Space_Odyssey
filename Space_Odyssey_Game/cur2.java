//Author =Abhisek Singh
public class cur2 {
    static int a = 40;
    static boolean b;

    public static void and() {
        if (a == 0) {
            b = true;
        } else if (a == 40) {
            b = false;
            a = 45;
        }
        if (a > 40) {
            --a;
        }
        if (b) {
            ++a;
        } else if (!b) {
            --a;
        }
    }
}

