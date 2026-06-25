package services;

import bean.Student;

import java.util.Scanner;

public class StudentRegistrationService extends AbstractRegistrationService {

    private Student[] list = new Student[0];


    @Override
    public void register() {
        System.out.println("Telebe sayi daxil edin");
        int count = new Scanner(System.in).nextInt();

        Student[] arr = new Student[count];
        for (int i = 0; i < arr.length; i++) {
            Student student = askAndFillStudent();
            arr[i] = student;
        }

        list = arr;
        Database.db.students = arr;
        Database.save();
    }

    @Override
    public void print() {
        Student[] list = Database.db.students;
        System.out.println("Qeydiyyatdan kechmish telebeler");
        for (int i = 0; i < list.length; i++) {
            Student student = list[i];
            System.out.println(i+"."+student);
        }
    }

    @Override
    public void find() {
        System.out.println("sechdiyiniz telebenin emailini daxil edin");
        String email = new Scanner(System.in).nextLine();

        Student foundStudent = null;
        for (int i = 0; i < list.length; i++) {
            Student student = list[i];
            if (student.getSmail().equals(email)) {
                foundStudent = student;
                break;
            }
        }

        System.out.println(foundStudent);
    }

    @Override
    public void delete(){
        print();
        System.out.println("Telebenin indexni elave edin");
        int indexStudent = new Scanner(System.in).nextInt();

        Student[] newList = new Student[list.length - 1];

        int counter = 0;
        for (int i = 0; i < list.length; i++){
            if (i == indexStudent) {
                continue;
            }

            newList[counter++] = list[i];
        }

        list = newList;
    }

    @Override
    public void add() {
        System.out.println("Telebeni daxil edin");

        Student student = askAndFillStudent();

        Student[] newList = new Student[list.length + 1];

        for (int i = 0; i < list.length; i++){
            newList[i] = list[i];
        }
        newList[newList.length-1] = student;
        list = newList;
        Database.db.students = list;
        Database.save();

    }


    private Student askAndFillStudent() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ad daxil edin");
        String name = sc.nextLine();

        System.out.println("Soyad daxil edin");
        String surname = sc.nextLine();

        System.out.println("Yash daxil edin");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Email daxil edin");
        String smail = sc.nextLine();

        System.out.println("Scholarship daxil edin");
        int scholarship = sc.nextInt();

        return new Student(name, surname, age, smail, scholarship);
    }
}
