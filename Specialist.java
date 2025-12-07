public class Specialist {
    private String name;
    private String email;
    private String speciality;
    private String degree;

    public Specialist(String name, String email, String speciality, String degree) {
        this.name = name;
        this.email = email;
        this.speciality = speciality;
        this.degree = degree;
    }

    @Override
    public String toString() {
        return name + ", " + email + ", " + speciality + ", " + degree;
    }
}