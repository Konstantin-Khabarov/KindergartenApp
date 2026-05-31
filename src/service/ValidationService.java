package service;

import service.validator.*;

public class ValidationService {
    private final Validator<String> nameValidator = new NameValidator();
    private final Validator<String> genderValidator = new GenderValidator();
    private final Validator<Integer> ageValidator = new AgeValidator();
    private final Validator<String> groupNameValidator = new GroupNameValidator();
    private final Validator<String> groupNumberValidator = new GroupNumberValidator();

    public boolean isValidName(String name) {
        return nameValidator.validate(name);
    }

    public boolean isValidGender(String gender) {
        return genderValidator.validate(gender);
    }

    public boolean isValidAge(int age) {
        return ageValidator.validate(age);
    }

    public boolean isValidGroupName(String name) {
        return groupNameValidator.validate(name);
    }

    public boolean isValidGroupNumber(String number) {
        return groupNumberValidator.validate(number);
    }
}
