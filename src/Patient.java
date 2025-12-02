public class Patient {
    private String name;
    private int age;
    private String disease;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(!(name.isEmpty())){
            this.name=name;
        }else{
            System.out.println("Name Cannot be empty");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age>=0){
            this.age = age;
        }else{
            System.out.println("Age Cannot be less than zero");
        }
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }
}
