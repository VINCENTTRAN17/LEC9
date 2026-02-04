
package lec9;

public class Student extends Person {

    int id;

    Student(String name, int id) {
        super(name);
        this.id = id;
    }

    void show() {
        super.show();
        System.out.println("ID: " + id);
    }
}

