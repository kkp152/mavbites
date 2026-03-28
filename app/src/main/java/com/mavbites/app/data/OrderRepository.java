package com.mavbites.app.data;

import com.mavbites.app.model.CartLine;
import com.mavbites.app.model.Order;
import com.mavbites.app.model.OrderStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class OrderRepository {
    private static OrderRepository instance;
    private final List<Order> orders = new ArrayList<>();
    private final List<Listener> listeners = new ArrayList<>();

    public interface Listener {
        void onOrdersChanged();
    }

    private OrderRepository() {}

    public static synchronized OrderRepository get() {
        if (instance == null) instance = new OrderRepository();
        return instance;
    }

    public void addListener(Listener l) {
        listeners.add(l);
    }

    public void removeListener(Listener l) {
        listeners.remove(l);
    }

    private void notifyChanged() {
        for (Listener l : new ArrayList<>(listeners)) l.onOrdersChanged();
    }

    public Order placeOrder(String userEmail, List<CartLine> lines) {
        Order o = new Order(userEmail, lines);
        orders.add(0, o);
        List<String> ids = new ArrayList<>();
        for (CartLine cl : o.getLines()) ids.add(cl.getItem().getId());
        MenuRepository.get().recordOrderLines(ids);
        NotificationRepository.get().onOrderPlaced(o.getUserEmail(), o.getId());
        notifyChanged();
        return o;
    }

    public List<Order> allOrders() {
        return Collections.unmodifiableList(new ArrayList<>(orders));
    }

    public List<Order> forUser(String email) {
        String e = email == null ? "" : email.trim().toLowerCase();
        List<Order> out = new ArrayList<>();
        for (Order o : orders) {
            if (o.getUserEmail() != null && o.getUserEmail().trim().toLowerCase().equals(e)) out.add(o);
        }
        out.sort(Comparator.comparingLong(Order::getPlacedAtMillis).reversed());
        return out;
    }

    public List<Order> pendingForAdmin() {
        List<Order> out = new ArrayList<>();
        for (Order o : orders) {
            if (o.getStatus() != OrderStatus.DELIVERED && o.getStatus() != OrderStatus.CANCELLED) out.add(o);
        }
        out.sort(Comparator.comparingLong(Order::getPlacedAtMillis).reversed());
        return out;
    }

    /** Notebook: Accept (pending → accepted / preparing). */
    public boolean adminAccept(String orderId) {
        Order o = find(orderId);
        if (o == null || o.getStatus() != OrderStatus.PENDING) return false;
        o.setStatus(OrderStatus.ACCEPTED);
        NotificationRepository.get().onOrderStatus(o.getUserEmail(), o.getId(), OrderStatus.ACCEPTED);
        notifyChanged();
        return true;
    }

    /** Notebook: Dispatch (toward out for delivery). */
    public boolean adminDispatch(String orderId) {
        Order o = find(orderId);
        if (o == null) return false;
        if (o.getStatus() == OrderStatus.ACCEPTED) {
            o.setStatus(OrderStatus.OUT_FOR_DELIVERY);
            NotificationRepository.get().onOrderStatus(o.getUserEmail(), o.getId(), OrderStatus.OUT_FOR_DELIVERY);
            notifyChanged();
            return true;
        }
        if (o.getStatus() == OrderStatus.OUT_FOR_DELIVERY) {
            o.setStatus(OrderStatus.DELIVERED);
            NotificationRepository.get().onOrderStatus(o.getUserEmail(), o.getId(), OrderStatus.DELIVERED);
            notifyChanged();
            return true;
        }
        return false;
    }

    public Order find(String orderId) {
        for (Order o : orders) if (o.getId().equals(orderId)) return o;
        return null;
    }
}
