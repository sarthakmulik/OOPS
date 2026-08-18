package trial;
interface animal {
    void sound();
}

interface pet {
    void play();
}

class dog implements animal, pet {

    public void sound() {
        System.out.println("dog barks");
    }

    public void play() {
        System.out.println("dog plays with ball");
    }
    public void eat(){
        System.out.println("dog is eating");
    }
}

public class subclass {

    public static void main(String[] args) {
        dog x = new dog();

        x.sound();
        x.play();
        x.eat();
    }
}
