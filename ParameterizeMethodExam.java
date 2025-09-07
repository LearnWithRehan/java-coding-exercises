public class ParameterizeMethodExam {
    static String getName(String Firstname, String Lastname){
        return Firstname+" "+Lastname;
    }
    public static void main(String[] args) {
        String fullname = getName("Rehan","Khan");
        System.out.println(fullname);
        fullname = getName("Khan","Rehan");
        System.out.println(fullname);
    }
}
