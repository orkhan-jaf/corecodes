package services;

import java.util.Scanner;

public abstract class AbstractRegistrationService implements RegistrationServiceInterface {

    @Override
    public void showMenu(){
        System.out.println("WhichService?\n" +
                "1.register\n" +
                "2.print\n" +
                "3.find\n" +
                "4.delete\n" +
                "5.add");

        int menu = new Scanner(System.in).nextInt();

        switch (menu){
            case 1 -> register();
            case 2 -> print();
            case 3 -> find();
            case 4 -> delete();
            case 5 -> add();
        }
    }
}
