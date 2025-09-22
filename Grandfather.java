class Grandfather {
    void show() {
        System.out.println("Grandfather's show method");
    }
}

class Father extends Grandfather {
    void display() {
        System.out.println("Father's display method");
    }
}

class Son extends Father {
    void print() {
        System.out.println("Son's print method");
    }
}

public class Main {
    public static void main(String[] args) {
        Son son = new Son();
        son.show();
        son.display();
        son.print();
    }
}
