package pl.test3.zadanienr3;

import java.io.Serial;

public class Worker extends Person {
    @Serial
    private static final long serialVersionUID = 1L;
    private String workingPosition;
    private double salary;

    public Worker(String firstName, String lastName, String personalIdentityNumber, String city, String workingPosition, double salary) {
        super(firstName, lastName, personalIdentityNumber, city);
        this.workingPosition = workingPosition;
        this.salary = salary;
    }

    public String getWorkingPosition() {
        return workingPosition;
    }

    public void setWorkingPosition(String workingPosition) {
        this.workingPosition = workingPosition;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public double income() {
        return salary;
    }

    @Override
    public String toString() {
        return super.toString() + "Worker{" +
                "workingPosition='" + workingPosition + '\'' +
                ", salary=" + salary +
                '}';
    }
}
