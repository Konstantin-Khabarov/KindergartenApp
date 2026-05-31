import controller.KindergartenController;
import factory.*;
import repository.KindergartenRepository;
import service.KindergartenService;
import service.ValidationService;
import view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        KindergartenRepository repository = RepositoryFactory.create();
        ValidationService validator = ValidatorFactory.create();
        KindergartenService service = ServiceFactory.create(repository, validator);
        KindergartenController controller = ControllerFactory.create(service);
        ConsoleView view = ViewFactory.create(controller);
        view.start();
    }
}
