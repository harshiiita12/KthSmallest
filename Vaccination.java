import java.util.Scanner;

abstract class Vaccine {
    int age;
    String nationality;

    Vaccine(int age, String nationality) {
        this.age = age;
        this.nationality = nationality;
    }

    public void firstDose() {
        if (nationality.equalsIgnoreCase("Indian") && age >= 18) {
            System.out.println("Your first dose Successfully Done.");
            System.out.println("Now you have to pay 250 Rs");
        } else {
            System.out.println("You are not eligible for the first dose.");
        }
    }

    public void secondDose() {
        if (nationality.equalsIgnoreCase("Indian") && age >= 18) {
            System.out.println("Your Second dose Successfully Done");
        } else {
            System.out.println("You are not eligible for the second dose.");
        }
    }

    abstract public void boosterDose();
}

class VaccinationSuccessful extends Vaccine {
    VaccinationSuccessful(int age, String nationality) {
        super(age, nationality);
    }

    @Override
    public void boosterDose() {
        if (nationality.equalsIgnoreCase("Indian") && age >= 18) {
            System.out.println("Your Booster dose Successfully Done");
        } else {
            System.out.println("You are not eligible for the booster dose.");
        }
    }
}

public class Vaccination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nationality: ");
        String nationality = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();

        Vaccine v = new VaccinationSuccessful(age, nationality);

        v.firstDose();
        v.secondDose();
        v.boosterDose();
    }
}
