package com.mpt.hotel.payments.service;

import com.mpt.hotel.payments.model.PaymentModel;
import com.mpt.hotel.payments.repository.InMemoryPaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InMemoryPaymentService implements PaymentService {
    private final InMemoryPaymentRepository repo;

    public InMemoryPaymentService(InMemoryPaymentRepository repo) { this.repo = repo; }

    @Override public List<PaymentModel> viewAll() { return repo.findAll(); }
    @Override public PaymentModel add(PaymentModel m) { return repo.add(m); }
    @Override public PaymentModel update(PaymentModel m) { return repo.update(m); }
    @Override public void delete(int id) { repo.delete(id); }
    @Override public PaymentModel findById(int id) { return repo.findById(id); }
    @Override public List<PaymentModel> findByReservationId(int reservationId) { return repo.findByReservationId(reservationId); }
    @Override public List<PaymentModel> viewAll(int page, int size) { return repo.findPaged(page, size); }
}
