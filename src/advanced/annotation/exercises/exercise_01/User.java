package advanced.annotation.exercises.exercise_01;

public class User {

    @NotNull
    @Email
    private String email;

    @NotNull
    @Password
    @MinLength(8)
    @MaxLength(32)
    private String password;

    public User( String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "USER=" + email + "." + password ;
    }
}
