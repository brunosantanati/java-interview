package com.bruno.santana;

import com.bruno.santana.enums.PaymentStatus;
import com.bruno.santana.model.Payment;
import com.bruno.santana.processor.PaymentProcessor;

public class Application {

    public static void main(String[] args) {
        Payment payment1 = new Payment(1, 50.0, "BRL", PaymentStatus.SUCCESS);
        Payment payment2 = new Payment(2, 50.0, "BRL", PaymentStatus.SUCCESS);
        Payment payment3 = new Payment(3, 200.0, "BRL", PaymentStatus.SUCCESS);
        Payment payment4 = new Payment(4, 10.0, "BRL", PaymentStatus.FAILED);
        Payment payment5 = new Payment(5, 20.0, "BRL", PaymentStatus.PENDING);

        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.addPayment(payment1);
        paymentProcessor.addPayment(payment2);
        paymentProcessor.addPayment(payment3);
        paymentProcessor.addPayment(payment4);
        paymentProcessor.addPayment(payment5);

        System.out.println("All payments:");
        System.out.println(paymentProcessor.getAllPayments());

        System.out.println("\nPending payments:");
        System.out.println(paymentProcessor.getPaymentsByStatus(PaymentStatus.PENDING));

        System.out.println("\nTotal number of payments:");
        System.out.println(paymentProcessor.getTotalNumberOfPayments());

        System.out.println("\nTotal amount of successful payments:");
        System.out.println(paymentProcessor.getTotalAmountOfSuccessfulPayments());

        System.out.println("\nTotal amount of successful payments (parallel):");
        System.out.println(paymentProcessor.getTotalAmountOfSuccessfulPaymentsParallel());

        System.out.println("\nAverage amount of successful payments:");
        System.out.println(paymentProcessor.getAverageAmountOfSuccessfulPayments());

        System.out.println("\nPayments sorted by amount (descending):");
        System.out.println(paymentProcessor.getPaymentsSortedByAmountDescending());
    }

}
