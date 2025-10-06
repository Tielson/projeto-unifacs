import managers.EventManager;
import managers.UserManager;
import ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        EventManager eventManager = new EventManager();
        UserManager userManager = new UserManager();
        
        ConsoleUI ui = new ConsoleUI(userManager, eventManager);
        ui.start();
    }
}
