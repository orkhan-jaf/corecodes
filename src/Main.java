import bean.Student;
import services.AbstractRegistrationService;
import services.AvailableServices;
import services.Database;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Database.load();

        while (true) {
            System.out.println(System.getProperty("user.dir"));
            System.out.println("""
                    Hansi service gormek isteyirsiz?
                    0.Muellimler
                    1.Telebeler""");

            int menu = new Scanner(System.in).nextInt();
            AbstractRegistrationService service = AvailableServices.getService(menu);

            service.showMenu();
        }
    }
}
