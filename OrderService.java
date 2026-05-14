// =========================
// OrderService.java
// =========================

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Page<Order> getOrderHistory(
            Long userId,
            String status,
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        // =========================
        // Chặn page âm
        // =========================
        if (page < 0) {
            page = 0;
        }

        // =========================
        // Validate sortBy
        // =========================
        List<String> allowedSortFields =
                List.of(
                        "createdAt",
                        "totalPrice"
                );

        if (!allowedSortFields.contains(sortBy)) {
            sortBy = "createdAt";
        }

        // =========================
        // Sort direction
        // =========================
        Sort sort;

        if ("asc".equalsIgnoreCase(direction)) {
            sort = Sort.by(sortBy).ascending();
        } else {
            sort = Sort.by(sortBy).descending();
        }

        Pageable pageable =
                PageRequest.of(page, size, sort);

        Page<Order> orderPage;

        // =========================
        // Filter theo status
        // =========================
        if (status != null
                && !status.equalsIgnoreCase("ALL")) {

            orderPage =
                    orderRepository
                            .findByUserIdAndStatus(
                                    userId,
                                    status,
                                    pageable
                            );

        } else {

            orderPage =
                    orderRepository
                            .findByUserId(
                                    userId,
                                    pageable
                            );
        }

        // =========================
        // Chặn page vượt giới hạn
        // =========================
        if (page >= orderPage.getTotalPages()
                && orderPage.getTotalPages() > 0) {

            pageable = PageRequest.of(
                    orderPage.getTotalPages() - 1,
                    size,
                    sort
            );

            if (status != null
                    && !status.equalsIgnoreCase("ALL")) {

                orderPage =
                        orderRepository
                                .findByUserIdAndStatus(
                                        userId,
                                        status,
                                        pageable
                                );

            } else {

                orderPage =
                        orderRepository
                                .findByUserId(
                                        userId,
                                        pageable
                                );
            }
        }

        return orderPage;
    }
}