interface Computer {
    void code();
}

class Laptop implements Computer {
    public void code() {
        System.out.println("Coding, debugging, and testing");
    }
}

class Desktop implements Computer {
    public void code() {
        System.out.println("Coding, debugging, and testing : Faster");
    }
}

class Developer {
    public void devApp(Computer com) {
        com.code();
    }
}

public class Interface {
    public static void main(String[] args) {
        Computer lap = new Laptop();
        Computer desk = new Desktop();

        Developer dev = new Developer();
        dev.devApp(desk);
    }
}

