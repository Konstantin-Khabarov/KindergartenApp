package factory;

import repository.KindergartenRepository;
import service.KindergartenService;
import service.ValidationService;

public class ServiceFactory {
    public static KindergartenService create(KindergartenRepository repository, ValidationService validator) {
        return new KindergartenService(repository, validator);
    }
}
