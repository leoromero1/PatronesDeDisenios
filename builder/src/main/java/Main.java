import org.example.Employee;
import org.example.domain.Address;
import org.example.domain.Contact;
import org.example.domain.Phone;

public class Main {
    public static void main(String[] args) {

        Employee employee = new Employee.EmployeeBuilder()
                .setName("Leonardo")
                .setLastName("Romero")
                .setDni(38611828)

                .setAddress(new Address("calle 116", "Berazategui", "Buenos Aires", 1884))
                .setAddress("calle 118", "Berazategui", "Buenos Aires", 1884)

                .setPhone(new Phone("1222", "1168054930", "12"))
                .setPhone("1222", "1168054930", "12")

                .setContact(new Contact("Benja",
                        new Phone("12345","1234","12"),
                        new Address("116", "berazategui", "Argentina", 1884)))
                .build();
        System.out.println("employee = " + employee);
    }
}
