public class Student {
    String name;
    int id;

    Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void display() {
        System.out.println("Name : " + name);
        System.out.println("ID   : " + id);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Nahid Bin Emu", 264723);
        s1.display();
    }
}
