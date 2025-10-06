package managers;

import models.User;
import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private List<User> users;
    private int nextId;
    private User currentUser;

    public UserManager() {
        this.users = new ArrayList<>();
        this.nextId = 1;
    }

    public User createUser(String nome, String email, String telefone, String cidade, String preferencias) {
        String id = String.valueOf(nextId++);
        User user = new User(id, nome, email, telefone, cidade, preferencias);
        users.add(user);
        return user;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    public User getUserById(String id) {
        return users.stream()
            .filter(u -> u.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean hasCurrentUser() {
        return currentUser != null;
    }
}
