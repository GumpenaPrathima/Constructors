public class Zero {
    int id;
    String name;

    Zero() {   // zero-parameter constructor
        id = 101;
        name = "Prathima";
    }

    public static void main(String[] args) {
        Zero obj = new Zero();
        System.out.println(obj.id);
        System.out.println(obj.name);
    }
}

