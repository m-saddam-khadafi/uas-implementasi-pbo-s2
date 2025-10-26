public class Student {
    int studentId;
    String name;
    String email;

    public Student(int studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return this.name;
    }

    public int getStudentId() {
        return this.studentId;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String newEmail) {
        if (newEmail != null && newEmail.contains("@")) {
            this.email = newEmail;
        } else {
            System.out.println("Invalid Email");
        }
    }

    public void displayInfo() {
        System.out.println("--- Student Info ---");
        System.out.println("ID : " + this.getStudentId());
        System.out.println("Name : " + this.getName());
        System.out.println("ID : " + this.getEmail());
    }
}
