package service.validator;

public class GroupNumberValidator implements Validator<String> {
    @Override
    public boolean validate(String number) {
        return number != null && !number.trim().isEmpty();
    }
}
