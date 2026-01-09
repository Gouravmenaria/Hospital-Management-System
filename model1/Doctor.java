package model1;

public class Doctor {
    private int id;
    private String name;
    private String specialization;

    public Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Doctor [ID=" + id + ", Name=" + name +
               ", Specialization=" + specialization + "]";
    }
}


