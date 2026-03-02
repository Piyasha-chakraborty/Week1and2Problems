import java.util.*;

public class UsernameAvailabilityChecker {

    private static HashMap<String, Integer> users = new HashMap<>();
    private static HashMap<String, Integer> attempts = new HashMap<>();

    public static boolean checkAvailability(String username) {
        attempts.put(username, attempts.getOrDefault(username, 0) + 1);
        return !users.containsKey(username);
    }

    public static List<String> suggestAlternatives(String username) {
        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            suggestions.add(username + i);
        }

        suggestions.add(username.replace("_", "."));
        return suggestions;
    }

    public static String getMostAttempted() {
        return Collections.max(attempts.entrySet(), Map.Entry.comparingByValue()).getKey();
    }

    public static void main(String[] args) {

        users.put("john_doe", 101);
        users.put("admin", 102);

        String username = "john_doe";

        if (checkAvailability(username)) {
            System.out.println("Username available");
        } else {
            System.out.println("Username taken");
            System.out.println("Suggestions: " + suggestAlternatives(username));
        }

        System.out.println("Most Attempted: " + getMostAttempted());
    }
}