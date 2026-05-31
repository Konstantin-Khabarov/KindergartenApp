package factory;

import controller.KindergartenController;
import view.ConsoleView;

public class ViewFactory {
    public static ConsoleView create(KindergartenController controller) {
        return new ConsoleView(controller);
    }
}
