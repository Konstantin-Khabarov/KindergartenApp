package service.validator;

public class AgeValidator implements Validator<Integer> {
    @Override
    public boolean validate(Integer age) {
        return age != null && age >= 1 && age <= 8;
    }
}
