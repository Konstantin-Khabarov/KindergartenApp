package service.validator;

public class GroupNameValidator implements Validator<String> {
    @Override
    public boolean validate(String name) {
        return name != null && !name.trim().isEmpty();
    }
}
