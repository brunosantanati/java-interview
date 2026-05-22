package com.bruno.santana.processor;

import com.bruno.santana.enums.PaymentStatus;
import com.bruno.santana.model.Payment;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PaymentProcessor {

    private List<Payment> payments = new ArrayList<>();

    public void addPayment(Payment payment) {
        this.payments.add(payment);
    }

    public List<Payment> getAllPayments() {
        return this.payments;
    }

    public List<Payment> getPaymentsByStatus(PaymentStatus status) {
        return this.payments.stream()
                .filter(p -> p.getStatus().equals(status)).collect(Collectors.toList());
    }

    public int getTotalNumberOfPayments() {
        return this.payments.size();
    }

    public double getTotalAmountOfSuccessfulPayments() {
        return this.payments.stream()
                .filter(p -> p.getStatus().equals(PaymentStatus.SUCCESS))
                .mapToDouble(Payment::getAmount)
                .sum();
    }

    public double getTotalAmountOfSuccessfulPaymentsParallel() {
        return this.payments.parallelStream()
                .filter(p -> p.getStatus().equals(PaymentStatus.SUCCESS))
                .mapToDouble(Payment::getAmount)
                .sum();
    }

    public double getAverageAmountOfSuccessfulPayments() {
        double totalAmount = this.getTotalAmountOfSuccessfulPayments();
        int quantityOfSuccessfulPayments = this.getPaymentsByStatus(PaymentStatus.SUCCESS).size();
        return totalAmount / quantityOfSuccessfulPayments;
    }

    public List<Payment> getPaymentsSortedByAmountDescending() {
        return this.payments.stream()
                .sorted(Comparator.comparing(Payment::getAmount).reversed())
                .collect(Collectors.toList());
    }

    public List<Payment> getPayments() {
        return payments;
    }
}
