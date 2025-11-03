package com.mpt.hotel.payments.service;

import com.mpt.hotel.payments.model.PaymentModel;

import java.util.List;

public interface PaymentService {
    List<PaymentModel> viewAll();
    PaymentModel add(PaymentModel m);
    PaymentModel update(PaymentModel m);
    void delete(int id);
    PaymentModel findById(int id);
    List<PaymentModel> findByReservationId(int reservationId);
    List<PaymentModel> viewAll(int page, int size);
}
