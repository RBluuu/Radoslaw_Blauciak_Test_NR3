package pl.test3.zadanienr3;

import java.io.Serial;

public class Student extends Person {
    @Serial
    private static final long serialVersionUID = 1L;
    private int group;
    private double scholarship;

    public Student(String firstName, String lastName, String personalIdentityNumber, String city, int group, double scholarship) {
        super(firstName, lastName, personalIdentityNumber, city);
        this.group = group;
        this.scholarship = scholarship;
    }

    public int getGroup() {
        return group;
    }

    public void setGroup(int group) {
        this.group = group;
    }

    public double getScholarship() {
        return scholarship;
    }

    public void setScholarship(double scholarship) {
        this.scholarship = scholarship;
    }

    @Override
    public double income() {
        return scholarship;
    }

    @Override
    public String toString() {
        return super.toString() + "Student{" +
                "group=" + group +
                ", scholarship=" + scholarship +
                '}';
    }
}
