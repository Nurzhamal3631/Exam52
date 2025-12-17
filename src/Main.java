//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        User user = new User("Nurzhamal", "nurzhamal@example.com");
        String formatted = UserFormatter.format(user);
        System.out.println("Formatted user: " + formatted);
        UserFileSaver saver = new UserFileSaver();
        saver.save(user, "user.txt");

        System.out.println("User data saved to file successfully!");
    }
}
