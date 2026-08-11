package Strings;

public class ExampleString {
    public static void main(String[] args) {
        String name = "Christopher";
        String name2 = "Christopher";

        System.out.println(name == name2);

        String name3 = new String("Christopher");

        System.out.println(name3 == name);

        System.out.println(name.toUpperCase());
        System.out.println(name);

        Persona persona = new Persona("Christopher", "Reyes");
        System.out.println(persona);
    }
}
