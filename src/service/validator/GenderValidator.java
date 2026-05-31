package service.validator;

public class GenderValidator implements Validator<String> {
    @Override
    public boolean validate(String gender) {
        return gender != null && (gender.equalsIgnoreCase("М") || gender.equalsIgnoreCase("Ж"));
    }
}
