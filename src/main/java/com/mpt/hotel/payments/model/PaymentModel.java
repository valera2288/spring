package com.mpt.hotel.payments.model;

import java.time.LocalDate;

public class PaymentModel {
    private int paymentId;
    private int reservationId;
    private int paymentStatusId;
    private double amount;
    private int paymentMethodId;
    private LocalDate paymentDate;

    public PaymentModel() {}

    public PaymentModel(int paymentId, int reservationId, int paymentStatusId, double amount, int paymentMethodId, LocalDate paymentDate) {
        this.paymentId = paymentId;
        this.reservationId = reservationId;
        this.paymentStatusId = paymentStatusId;
        this.amount = amount;
        this.paymentMethodId = paymentMethodId;
        this.paymentDate = paymentDate;
    }

    public int getPaymentId() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }

    public int getReservationId() { return reservationId; }
    public void setReservationId(int reservationId) { this.reservationId = reservationId; }

    public int getPaymentStatusId() { return paymentStatusId; }
    public void setPaymentStatusId(int paymentStatusId) { this.paymentStatusId = paymentStatusId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public int getPaymentMethodId() { return paymentMethodId; }
    public void setPaymentMethodId(int paymentMethodId) { this.paymentMethodId = paymentMethodId; }

    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }
}
