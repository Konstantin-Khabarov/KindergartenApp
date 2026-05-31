package service.validator;

public class NameValidator implements Validator<String> {
    @Override
    public boolean validate(String name) {
        return name != null && !name.trim().isEmpty() && name.matches("[а-яА-ЯёЁ\\s-]+");
    }
}
