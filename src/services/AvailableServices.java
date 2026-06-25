package services;

public class AvailableServices {

     private static final AbstractRegistrationService[] services = {
             new TeacherRegistrationService(),
             new StudentRegistrationService()
     };

    public static AbstractRegistrationService getService(int xidmet) {
        return services[xidmet];
    }
}
