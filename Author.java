package task_1;

public class Author {
    private String name;
    private String email;
    private char gender; // 'm' or 'f' (or other)

    public Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        this.gender = gender;
    }

    // getters
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public char getGender() {
        return gender;
    }

    // setters (если понадобятся)
    public void setEmail(String email) {
        this.email = email;
    }

    // формат: Author[name=?,email=?,gender=?]
    @Override
    public String toString() {
        return "Author[name=" + name + ",email=" + email + ",gender=" + gender + "]";
    }
}

