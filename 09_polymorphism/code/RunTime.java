class Payment {
    public void makePayment() {
        System.out.println("Making a payment");
    }
}

class PhonePay extends Payment {
    @Override
    public void makePayment() {
        System.out.println("Making a PhonePay payment");
    }
}

class GPay extends Payment {
    @Override
    public void makePayment() {
        System.out.println("Making a GPay payment");
    }
}

public class RunTime {
    public static void main(String[] args) {
        Payment payment1 = new PhonePay();
        Payment payment2 = new GPay();

        payment1.makePayment(); // Output: Making a PhonePay payment
        payment2.makePayment(); // Output: Making a GPay payment
    }
}
