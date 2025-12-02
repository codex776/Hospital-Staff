public class Doctor extends Staff {
    private int specialization;

    public Doctor(String name, String department, int specialization) {
        super(name, department);
        this.specialization = specialization;
    }

    public Doctor(String name, String department) {
        super(name, department);
    }

    public int getSpecialization() {
        return specialization;
    }

    public void setSpecialization(int specialization) {
        this.specialization = specialization;
    }

    @Override
    public void work() {
        System.out.print("Doctor"+getName() +" specialized in "+getSpecialization());
        super.work();
    }

    @Override
    protected double calculatePay() {
        double salary=1500000;
        if (specialization>0){
            int count=specialization;
            for(int i=0;i<count;i++){
                salary+=50000;
            }
        }
        return salary;
    }

    @Override
    public String toString() {
        return "\nDoctor"+
                super.toString()+
                "No of Specializations:"+specialization
                +"\nSalary:"+calculatePay()+"\n";
    }
}
