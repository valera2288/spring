package com.mpt.hotel.payments.repository;

import com.mpt.hotel.payments.model.PaymentModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryPaymentRepository {
    private final List<PaymentModel> items = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public PaymentModel add(PaymentModel m) {
        m.setPaymentId(idCounter.getAndIncrement());
        items.add(m);
        return m;
    }

    public PaymentModel update(PaymentModel m) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getPaymentId() == m.getPaymentId()) {
                items.set(i, m);
                return m;
            }
        }
        return null;
    }

    public void delete(int id) { items.removeIf(p -> p.getPaymentId() == id); }

    public List<PaymentModel> findAll() { return new ArrayList<>(items); }

    public PaymentModel findById(int id) {
        return items.stream().filter(p -> p.getPaymentId() == id).findFirst().orElse(null);
    }

    public List<PaymentModel> findByReservationId(int reservationId) {
        List<PaymentModel> res = new ArrayList<>();
        for (PaymentModel p : items) if (p.getReservationId() == reservationId) res.add(p);
        return res;
    }

    public List<PaymentModel> findPaged(int page, int size) {
        if (page < 0 || size <= 0) return List.of();
        int start = page * size; int end = Math.min(start + size, items.size());
        if (start >= items.size()) return List.of();
        return items.subList(start, end);
    }
}
