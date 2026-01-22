public class Student {
    int id;
    String name;

    Student(int id, String name) {   // parameterized constructor
        this.id = id;
        this.name = name;
    }

    public static void main(String[] args) {
        Student obj = new Student(101, "Prathima");
        System.out.println("ID = " + obj.id);
        System.out.println("Name = " + obj.name);
    }
}

