import java.util.Objects;

public class Owner {
    private String cmnd; // 12 digits
    private String fullName;
    private String email;

    public Owner(String cmnd, String fullName, String email) {
        if (!cmnd.matches("\\\\n\\d{12}")) throw new IllegalArgumentException("CMND must be exactly 12 digits.");
        if (fullName == null || fullName.trim().isEmpty()) throw new IllegalArgumentException("Full name required.");
        if (!EmailValidator.isValid(email)) throw new IllegalArgumentException("Invalid email format.");
        this.cmnd = cmnd;
        this.fullName = fullName.trim();
        this.email = email.trim();
    }

    public String getCmnd() {
        return cmnd;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return String.format("Owner[cmnd=%s, name=%s, email=%s]", cmnd, fullName, email);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Owner)) return false;
        Owner owner = (Owner) o;
        return cmnd.equals(owner.cmnd);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cmnd);
    }
}
