public class Nurse extends Staff {
    private String shift;

    public Nurse(String name, String department, String shift) {
        super(name, department);
        this.shift = shift;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    @Override
    public void work() {
        System.out.print("Nurse "+getName());
        super.work();
        System.out.print(getShift().toLowerCase()+" shift");
    }

    @Override
    protected double calculatePay() {
        double salary=900000;
        if (shift.equalsIgnoreCase("evening")){
            salary+=100000;
        } else if (shift.equalsIgnoreCase("night")) {
            salary+=200000;
        }else {
            salary+=0;
        }
        return salary;
    }

    @Override
    public String toString() {
        return "\nNurse" +
                super.toString()+
                "shift:" + shift  +
                "\nSalary:" + calculatePay() + "\n";
    }
}

