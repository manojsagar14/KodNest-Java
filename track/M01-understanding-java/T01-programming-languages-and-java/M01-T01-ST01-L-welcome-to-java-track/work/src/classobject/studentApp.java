package classobject;

public class studentApp {
    public static void main(String[] args) {
        student s1 = new student();
        s1.roll = 12;
        s1.name = "Raja";
        System.out.println(s1.roll);
        System.out.println(s1.name);

        s1.run();
    }

}
