import java.util.List;

public class AuthManager {

    public static User login(String username, String password, List<User> users) {
        for (User u : users) {
            System.out.println("trying "+ username+ " == "+ u.getUsername()+", "+password+" == " +u.checkPassword(password));
            if (u.getUsername().equals(username) && u.checkPassword(password)) {
                return u;
            }
        }
        return null;
    }
}

