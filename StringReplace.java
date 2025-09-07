public class StringReplace {
    public static void main(String[] args) {
        String name = "This is my name";

        System.out.println(name.replace("my", "Our"));
        System.out.println(name.replaceFirst("is", "was"));
        System.out.println(name.replaceAll("is","was"));
    }
}
