package factory;

import controller.KindergartenController;
import service.KindergartenService;

public class ControllerFactory {
    public static KindergartenController create(KindergartenService service) {
        return new KindergartenController(service);
    }
}
