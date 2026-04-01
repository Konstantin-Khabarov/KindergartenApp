package service;

public class ValidationService {

    public boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty() && name.matches("[а-яА-ЯёЁ\\s-]+");
    }

    public boolean isValidGender(String gender) {
        return gender != null && (gender.equalsIgnoreCase("М") ||
                gender.equalsIgnoreCase("Ж"));
    }

    public boolean isValidAge(int age) {
        return age >= 1 && age <= 8;
    }

    public boolean isValidGroupNumber(String number) {
        return number != null && !number.trim().isEmpty();
    }

    public boolean isValidGroupName(String name) {
        return name != null && !name.trim().isEmpty();
    }
}