interface Payment {
    void pay(double amount);
}

class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " BDT in Cash.");
    }
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " BDT using Credit/Debit Card.");
    }
}

class MobileBanking implements Payment {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " BDT via Mobile Banking.");
    }
}

public class Main {
    public static void main(String[] args) {
        Payment p1 = new CashPayment();
        Payment p2 = new CardPayment();
        Payment p3 = new MobileBanking();

        p1.pay(500);
        p2.pay(1200);
        p3.pay(750);
    }
}
