package services;

import bean.Teacher;

import java.util.Scanner;

public class TeacherRegistrationService extends AbstractRegistrationService {

    public Teacher[] list = new Teacher[0];

    @Override
    public void register() {
        System.out.println("Muellim sayi daxil edin");
        int tcount = new Scanner(System.in).nextInt();

        Teacher[] tarr = new Teacher[tcount];
        for (int i = 0; i < tarr.length; i++) {
            Teacher teacher = askAndFillTeacher();
            tarr[i] = teacher;
        }

        list = tarr;
        Database.db.teachers = tarr;
        Database.save();
    }

    @Override
    public void print() {
        Teacher[] list = Database.db.teachers;
        System.out.println("Qeydiyyatdan kechmish muellimler");
        for (int i = 0; i < list.length; i++) {
            Teacher teacher = list[i];
            System.out.println(i+"."+teacher);
        }
    }

    @Override
    public void find() {
        System.out.println("sechdiyiniz muellimin emailini daxil edin");
        String email = new Scanner(System.in).nextLine();

        Teacher foundTeacher = null;
        for (int i = 0; i < list.length; i++) {
            Teacher teacher = list[i];
            if (teacher.getEmail().equals(email)) {
                foundTeacher = teacher;
                break;
            }
        }
        System.out.println(foundTeacher);
    }

    @Override
    public void delete() {
        print();
        System.out.println("Muellimin indexni elave edin");
        int indexTeacher = new Scanner(System.in).nextInt();

        Teacher[] newList = new Teacher[list.length - 1];

        int counter = 0;
        for (int i = 0; i < list.length; i++) {

            if (indexTeacher == i)
              continue;

           newList[counter++] = list[i];
            }
        list = newList;
    }

    @Override
    public void add() {
        System.out.println("Muellimi daxil edin");
        Teacher teacher = askAndFillTeacher();

        Teacher[] newList = new Teacher[list.length + 1];

        for (int i = 0; i < list.length; i++){
            newList[i] = list[i];

        }
        newList[newList.length - 1] = teacher;
        list = newList;
    }

    private Teacher askAndFillTeacher() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Muellim Ad daxil edin");
        String name = sc.nextLine();

        System.out.println("Muellim Soyad daxil edin");
        String surname = sc.nextLine();

        System.out.println("Muellim Yash daxil edin");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Muellim Email daxil edin");
        String email = sc.nextLine();

        System.out.println("Salary daxil edin");
        int salary = sc.nextInt();

        return new Teacher(name, surname, age, email, salary);

    }

}
