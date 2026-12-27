class MathOps {
    public int add(int a, int b) {
        return a + b;
    }

    public int square(int n) {
        return n * n;
    }
}

class StringOps {
    public String toUpper(String s) {
        return s.toUpperCase();
    }

    public int length(String s) {
        return s.length();
    }
}

public class Main {
    public static void main(String[] args) {
        MathOps m = new MathOps();
        StringOps s = new StringOps();

        System.out.println("Sum       : " + m.add(10, 5));
        System.out.println("Square    : " + m.square(4));
        System.out.println("Uppercase : " + s.toUpper("java"));
        System.out.println("Length    : " + s.length("java"));
    }
}
