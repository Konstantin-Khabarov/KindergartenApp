package factory;

import service.ValidationService;

public class ValidatorFactory {
    public static ValidationService create() {
        return new ValidationService();
    }
}
