import java.util.Scanner;

class Permissions {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    static int grant(int current, int flag) {
        return current | flag;
    }

    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    static String describe(int current) {
        String result = "";

        if (has(current, ENTER))
            result += "ENTER|";

        if (has(current, LOCK))
            result += "LOCK|";

        if (has(current, GUEST))
            result += "GUEST|";

        if (has(current, FREEZE))
            result += "FREEZE|";

        if (result.equals(""))
            return "NONE";

        return result.substring(0, result.length() - 1);
    }

    public static void main(String[] args) {

        int p = 0;

        p = grant(p, ENTER);
        p = grant(p, GUEST);

        System.out.println("After grant: " + describe(p));

        p = toggle(p, LOCK);

        System.out.println("After toggle: " + describe(p));

        p = revoke(p, ENTER);

        System.out.println("After revoke: " + describe(p));
    }
}
