public class Test1 {
    public static void main(String[] args) {
      byte b = 10;
      switch (b){
          case 10:
              System.out.println("10");
          case 11:
              System.out.println("11");
          case 12:
              System.out.println("12");
          case 13:
              System.out.println("13");

          case 14:{
              System.out.println("14");
          }
          case 127:{
              System.out.println("127");
          }
//          case 128:{
//              System.out.println("128");
//          }
      }
    }
}
