package com.javaProj.javaProj;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.h2.mvstore.Page;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.javaProj.javaProj.entity.AddressEntity;
import com.javaProj.javaProj.entity.OrderEntity;
import com.javaProj.javaProj.repository.OrderRepository;

@SpringBootTest
public class MongoTest2 {

    @Autowired
    private OrderRepository orderRepository;

    @Test
    public void testCreateOrder() {
        OrderEntity order = OrderEntity.builder()
                .price(50.00)
                .quantity(50)
                .address(AddressEntity.builder()
                                        .city("Fbd")
                                        .country("Ind")
                                        .line1("A67")
                                        .state("Hry")
                                        .zipCode("121004")
                                        .build()
                        )                   
                .status("Complete")
                .build();

        order = orderRepository.insert(order);
        System.out.println("Created Order with Address is : " + order);
    }

    // @Test
    // void paginationExample() {
    //     // Create some test data
    //     for (int i = 0; i < 20; i++) {
    //         orderRepository.save(OrderEntity.builder()
    //                 .status("pending")
    //                 .quantity(i)
    //                 .price(i * 10.0)
    //                 .build());
    //     }

    //     // Paginate results
    //     Pageable pageable = PageRequest.of(0, 5, Sort.by("totalPrice").descending());
    //     org.springframework.data.domain.Page<OrderEntity> page = orderRepository.findAll(pageable);

    //     assertEquals(5, page.getContent().size());
    //     assertEquals(20, page.getTotalElements());
    //     assertEquals(4, page.getTotalPages());
    // }


    
}
