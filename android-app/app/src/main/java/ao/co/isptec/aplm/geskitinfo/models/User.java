package ao.co.isptec.aplm.geskitinfo.models;

public class User {
    private String email;
    private String area;

    public User() {
    }

    public User(String email, String area) {
        this.email = email;
        this.area = area;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
