package ingridbriscan.DTO;

public class RegistrationData {
    public final String first;
    public final String last;
    public final String email;
    public final String phone;
    public final String password;
    public final String confirmPw;
    public final String gender;
    public final boolean is18;

    public RegistrationData(String first, String last, String email, String phone,
                            String password, String confirmPw,
                            String gender, boolean is18) {
        this.first = first;
        this.last = last;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.confirmPw = password;
        this.gender = gender;
        this.is18 = is18;
    }

}
