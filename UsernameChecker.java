import java.util.HashSet;

public class UsernameChecker {
    public static void main(String[] args) {
        HashSet<String> usernames = new HashSet<>();

        // TODO 1: Add usernames
        usernames.add("ali");
        usernames.add("leyla");
        usernames.add("murad");
        usernames.add("ali");
        usernames.add("nigar");
        usernames.add("leyla");

        System.out.println("Unique usernames:");
        // TODO 2: Print using forEach lambda
        usernames.forEach(u -> System.out.println(u));

        System.out.println("\nChecking username:");
        String newUsername = "ali";

        // TODO 3: If username exists print "already taken", otherwise add it
        if (usernames.contains(newUsername)) {
            System.out.println("Username already taken");
        } else {
            usernames.add(newUsername);
            System.out.println("Username added");
        }
    }
}