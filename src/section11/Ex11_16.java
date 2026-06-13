package section11;
class Animal {
}

class Pig extends Animal {

}

public class Ex11_16 {
    public static void main(String[] args) {
        Pig pig1 = new Pig();
        Pig pig2 = new Pig();
        Animal animal1 = pig1;

        System.out.println(animal1 instanceof Animal);
        System.out.println(animal1 instanceof Pig);
        System.out.println(pig2 instanceof Pig);
        System.out.println(pig2 instanceof Animal);

        Animal animal = new Animal();
        // animal 객체는 pig의 instance가 아님 
        System.out.println(animal instanceof Pig);
    }
    
}
