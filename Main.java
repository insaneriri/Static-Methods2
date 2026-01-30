class Example {
    static void displayMessage() {
    System.out.println("This is a static method");
    }
}

public class Main {
    static void displayMessage() {
        System.out.println("This is a non-static method");
    }
}

public class Main {
    public static void main(String[] args) {
        Example.displayMessage();
        
    }
}