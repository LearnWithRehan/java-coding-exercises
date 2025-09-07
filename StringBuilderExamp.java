public class StringBuilderExamp {
    public static void main(String[] args) {
        String s = "rehank";
        System.out.println("Original String:-"+s);
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = s.length()-2; i>=0; i -= 2){
            stringBuilder.append(s.charAt(i));
            stringBuilder.append(s.charAt(i+1));
        }
        System.out.println("Reverse String two char at a time:- "+ stringBuilder.toString());
    }
}
