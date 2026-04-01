import controller.KindergartenController;
import repository.KindergartenRepository;
import service.KindergartenService;
import service.ValidationService;
import view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        KindergartenRepository repository = new KindergartenRepository();
        ValidationService validator = new ValidationService();
        KindergartenService service = new KindergartenService(repository, validator);
        KindergartenController controller = new KindergartenController(service);
        ConsoleView view = new ConsoleView(controller);

        view.start();
    }
}