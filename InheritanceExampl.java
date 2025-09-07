class Animal{
    void eat(){
        System.out.println("This animals  eat foods");
    }
}

class Dog extends Animal{
    void Bark(){
        System.out.println("This dog bark");
    }
}

public class InheritanceExampl {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.Bark();
    }
}
