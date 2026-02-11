public class BuilderBefore {
    public static void main(String[] args) {
        User user1 = new User("Nam", "Nguyen", 18, null, "0123456789", null, null, null);

        // Vấn đề ở đây là Constructor có quá nhiều tham số đầu vào => Builder Pattern sing ra để giải quyêt vấn đề này

        System.out.println(user1);
    }
}

class User {
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String phone;
    private String address;
    private String gender;
    private String occupation;

    public User(String firstName, String lastName, int age, String email, 
        String phone, String address, String gender, String occuptaion) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.gender = gender;
        this.occupation = occuptaion;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getGender() {
        return this.gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getOccupation() {
        return this.occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    @Override
    public String toString() {
        return String.format("User[firstName=%s, lastName=%s, age=%d, gender=%s]", this.firstName, this.lastName, this.age, this.gender);
    }
}
