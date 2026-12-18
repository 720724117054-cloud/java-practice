
class User {
    String username;
    int attempts = 0;
    boolean locked = false;

    static int maxAttempts;

    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded");
    }

    User(String username) {
        this.username = username;
    }

    void login(boolean correctPassword) {
        if (locked) {
            System.out.println(username + " Account is Locked");
        }
        else if (correctPassword) {
            System.out.println(username + " Login Successful");
            attempts = 0;
        }
        else {
            attempts++;

            System.out.println(username + " Incorrect Password");
            System.out.println("Attempts: " + attempts);

            if (attempts >= maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked");
            }
        }
    }

    static boolean eligibleForLogin(User u) {
        return !u.locked;
    }
}

public class LoginSecurity {
    public static void main(String[] args) {
        User u1 = new User("Arun");
        User u2 = new User("Priya");
        User u3 = new User("Divya");

        u1.login(true);

        u2.login(false);
        u2.login(false);
        u2.login(false);

        u3.login(false);

        System.out.println("Arun Eligible: "
                + User.eligibleForLogin(u1));

        System.out.println("Priya Eligible: "
                + User.eligibleForLogin(u2));

        System.out.println("Divya Eligible: "
                + User.eligibleForLogin(u3));
    }
}
