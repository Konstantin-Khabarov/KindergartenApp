package servlet;

import controller.KindergartenController;
import factory.*;
import repository.KindergartenRepository;
import service.KindergartenService;
import service.ValidationService;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        KindergartenRepository repository = RepositoryFactory.create();
        ValidationService validator = ValidatorFactory.create();
        KindergartenService service = ServiceFactory.create(repository, validator);
        KindergartenController controller = ControllerFactory.create(service);
        sce.getServletContext().setAttribute("controller", controller);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {}
}
