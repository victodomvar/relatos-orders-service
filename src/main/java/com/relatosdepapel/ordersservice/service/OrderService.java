package com.relatosdepapel.ordersservice.service;

import com.relatosdepapel.ordersservice.client.CatalogueClient;
import com.relatosdepapel.ordersservice.dto.BookResponse;
import com.relatosdepapel.ordersservice.dto.CreateOrderRequest;
import com.relatosdepapel.ordersservice.dto.OrderResponse;
import com.relatosdepapel.ordersservice.entity.PurchaseOrder;
import com.relatosdepapel.ordersservice.exception.BookNotFoundException;
import com.relatosdepapel.ordersservice.exception.OrderNotFoundException;
import com.relatosdepapel.ordersservice.repository.PurchaseOrderRepository;
import feign.FeignException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class OrderService {

    private static final String CREATED_STATUS = "CREATED";

    private final PurchaseOrderRepository purchaseOrderRepository;
    private final CatalogueClient catalogueClient;

    public OrderService(PurchaseOrderRepository purchaseOrderRepository, CatalogueClient catalogueClient) {
        this.purchaseOrderRepository = purchaseOrderRepository;
        this.catalogueClient = catalogueClient;
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> findAll() {
        return purchaseOrderRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public OrderResponse getById(Long id) {
        return toResponse(findById(id));
    }

    public OrderResponse create(CreateOrderRequest request) {
        BookResponse book = findBook(request.bookId());

        PurchaseOrder order = new PurchaseOrder();
        order.setBookId(request.bookId());
        order.setCustomerEmail(request.customerEmail());
        order.setQuantity(request.quantity());
        order.setUnitPrice(book.price());
        order.setTotalPrice(book.price().multiply(BigDecimal.valueOf(request.quantity())));
        order.setStatus(CREATED_STATUS);
        order.setCreatedAt(LocalDateTime.now());

        return toResponse(purchaseOrderRepository.save(order));
    }

    public void delete(Long id) {
        PurchaseOrder order = findById(id);
        purchaseOrderRepository.delete(order);
    }

    private PurchaseOrder findById(Long id) {
        return purchaseOrderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    private BookResponse findBook(Long id) {
        try {
            return catalogueClient.getBook(id);
        } catch (FeignException.NotFound exception) {
            throw new BookNotFoundException(id);
        }
    }

    private OrderResponse toResponse(PurchaseOrder order) {
        return new OrderResponse(
                order.getId(),
                order.getBookId(),
                order.getCustomerEmail(),
                order.getQuantity(),
                order.getUnitPrice(),
                order.getTotalPrice(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }
}
