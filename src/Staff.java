public class Staff {
    private String name;
    private String department;

    public Staff(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void work(){
        System.out.print(" is working ");
    }

    protected double calculatePay(){
        double salary=0.0;

        return salary;
    }

    @Override
    public String toString() {
        return "\nname:" + name  +
                "\ndepartment:" + department + '\n';
    }
}
