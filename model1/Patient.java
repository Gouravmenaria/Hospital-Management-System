package model1;

public class Patient {
    private int id;
    private String name;
    private int age;
    private String disease;

    public Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Patient [ID=" + id + ", Name=" + name +
               ", Age=" + age + ", Disease=" + disease + "]";
    }
}


