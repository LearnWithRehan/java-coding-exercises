public class Ploymorphismexamp {
    void cat(){
        System.out.println("1");
    }
    void cat(int a){
        System.out.println("2");
    }
    public static void main(String[] args) {
        Ploymorphismexamp pl = new Ploymorphismexamp();
        pl.cat();
        pl.cat(10);
    }
}
