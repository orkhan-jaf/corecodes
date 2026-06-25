package services;

import bean.Student;
import bean.Teacher;

import java.io.*;

public class Database implements Serializable {
    private static final long serialVersionUID = 1L;

    Teacher[] teachers;
    Student[] students;

    public static Database db = new Database();

    public static void load() {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("database.obj"));
             db = (Database) ois.readObject();

             ois.close();
        }
        catch (Exception e){
           e.printStackTrace();
        }

    }

    public static void save() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("database.obj"));
            oos.writeObject(db);
            oos.close();

            System.out.println("Databes-e ugurla save edildi");

        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

}
