import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

    Staff[] staff={
            new Doctor("John","Clinical"),
            new Nurse("Anna","Ward","Evening"),
            new Doctor("Ian","Optician",2)
    };

    for (Staff s: staff){
        System.out.println(s);
    }
    }
}