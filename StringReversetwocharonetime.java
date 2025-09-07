public class StringReversetwocharonetime {
    public static void main(String[] args) {
        String s = "rhankhan";
        StringBuilder result = new StringBuilder();

        // Loop from end in steps of 2
        for (int i = s.length() - 2; i >= 0; i -= 2) {
            result.append(s.charAt(i));
            result.append(s.charAt(i + 1));
        }

        System.out.println("Reversed String (2 at a time): " + result.toString());
    }
}
