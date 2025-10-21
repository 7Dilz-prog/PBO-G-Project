import com.univ.Person;


public class Main {
    public static void main(String[] args) throws Exception{
        Person person1 = new Person("Delsyad ", 19, "Taman Kenari");

        person1.displayInfo();

        person1.setName("Dilz");
        person1.setAge(19);

        System.out.println("\nInformasi Baru");
        person1.displayInfo();
    }
}