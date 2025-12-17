public class UserFormatter {
    public static String format(User user) {
        return "User{name='" + user.getName() + "',email='" + user.getEmail() + "'}";
    }
}
