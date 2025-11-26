public class Main {
    public static void main(String[] args) {

        Staff st = new Staff("Kamronbek");

        double salary = st.sunnatullaev73248_salaryToPay(160, 20);
        double overtime = st.sunnatullaev73248_salaryForOvertime(10, 20);
        boolean bonus = Salary.sunnatullaev73248_checkBonus(4);

        System.out.println("Normal salary: " + salary);
        System.out.println("Overtime salary: " + overtime);
        System.out.println("Receives bonus: " + bonus);
    }
}

interface Salary {
    double sunnatullaev73248_salaryToPay(int hours, double rate);

    default double sunnatullaev73248_salaryForOvertime(int hours, double rate) {
        return hours * rate * 1.5;
    }

    static boolean sunnatullaev73248_checkBonus(int yearsOfExperience) {
        return yearsOfExperience > 3;
    }
}

class Person {
    String name;

    public Person(String name) {
        this.name = name;
    }
}

class Staff extends Person implements Salary {

    public Staff(String name) {
        super(name);
    }

    @Override
    public double sunnatullaev73248_salaryToPay(int hours, double rate) {
        return hours * rate;
    }
}
