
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

        result += has(current, ENTER) ? "ENTER" : "";
        result += has(current, LOCK) ?
                (result.isEmpty() ? "LOCK" : "|LOCK") : "";
        result += has(current, GUEST) ?
                (result.isEmpty() ? "GUEST" : "|GUEST") : "";
        result += has(current, FREEZE) ?
                (result.isEmpty() ? "FREEZE" : "|FREEZE") : "";

        return result.isEmpty() ? "NONE" : result;
    }

    public static void main(String[] args) {

        int permissions = 0;

        permissions = grant(permissions, ENTER);
        permissions = grant(permissions, GUEST);
        System.out.println(describe(permissions));

        permissions = toggle(permissions, LOCK);
        System.out.println(describe(permissions));

        permissions = revoke(permissions, ENTER);
        System.out.println(describe(permissions));
    }
}
