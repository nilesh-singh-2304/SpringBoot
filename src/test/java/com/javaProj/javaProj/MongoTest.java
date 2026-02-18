package com.javaProj.javaProj;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;
import java.util.List;

import org.bson.types.ObjectId;
import org.h2.mvstore.Page;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.BasicQuery;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import com.javaProj.javaProj.entity.AddressEntity;
import com.javaProj.javaProj.entity.OrderEntity;
import com.javaProj.javaProj.entity.ProductEntity;
import com.javaProj.javaProj.repository.OrderRepository;
import com.javaProj.javaProj.repository.ProductRepository;
import com.mongodb.client.result.UpdateResult;

@SpringBootTest
class MongoTest {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Test
    public void testCreateOrder() {
        OrderEntity order = OrderEntity.builder()
                .price(50.00)
                .quantity(50)
                .status("Complete")
                .address(AddressEntity.builder()
                        .city("Fbd")
                        .country("Ind")
                        .line1("A67")
                        .state("Hry")
                        .zipCode("121004")
                        .build())
                .build();

        order = orderRepository.insert(order);
        System.out.println("Created Order is : " + order);
    }

    @Test
    public void testOrderFetch() {
        List<OrderEntity> orders = orderRepository.findByAddressCity("Fbd");

        orders.forEach(System.out::println);
    }

    @Test
    void createProduct() {
        ProductEntity laptop = ProductEntity.builder()
                .name("Gaming Laptop")
                .category("Electronics")
                .price(1299.99)
                .stock(10)
                .build();
        laptop = productRepository.save(laptop);

        System.out.println("Laptop saved is : " + laptop);

        OrderEntity order = OrderEntity.builder()
                .price(50.00)
                .quantity(50)
                .status("Complete")
                .products(List.of(laptop))
                .address(AddressEntity.builder()
                        .city("Fbd")
                        .country("Ind")
                        .line1("A67")
                        .state("Hry")
                        .zipCode("121004")
                        .build())
                .build();

        order = orderRepository.insert(order);
        System.out.println("Created Order is : " + order);

    }

    // @Test
    // void paginationExample() {
    // // Create some test data
    // for (int i = 0; i < 20; i++) {
    // orderRepository.save(OrderEntity.builder()
    // .status("pending")
    // .quantity(i)
    // .price(i * 10.0)
    // .build());
    // }

    // // Paginate results
    // Pageable pageable = PageRequest.of(0, 5, Sort.by("totalPrice").descending());
    // org.springframework.data.domain.Page<OrderEntity> page =
    // orderRepository.findAll(pageable);

    // assertEquals(5, page.getContent().size());
    // assertEquals(20, page.getTotalElements());
    // assertEquals(4, page.getTotalPages());
    // }

    // despite using the mongo repository we can directly use mongo template , the
    // mongo repo also uses the same in the backend
    // mongo template helps to :
    // Dynamic queries based on user input
    // Complex conditions with multiple optional parameters
    // Aggregations and data transformations
    // Bulk operations and updates

    @Test
    public void mongoTemp() {
        // List<OrderEntity> orderList = mongoTemplate.findAll(OrderEntity.class);
        Query query = new Query(
                Criteria.where("status").is("pending") // ye can use this too : in("pending" , "ready")
                        .and("totalPrice").gt(120));

        // Using OR Conditions
        // Criteria criteria = new Criteria().orOperator(
        // Criteria.where("status").is("pending"),
        // Criteria.where("status").is("processing"));

        // Complex Nested Conditions
        // Criteria criteria = new Criteria().andOperator(
        // Criteria.where("totalPrice").gte(50),
        // new Criteria().orOperator(
        // Criteria.where("status").is("pending"),
        // Criteria.where("quantity").gt(10)));

        // Query query = new Query(criteria);

        // we can also do projection on queries like :
        // query.fields().include(null);
        // we also have projections like likit , etc etc;
        List<OrderEntity> orderList = mongoTemplate.find(query, OrderEntity.class);
        System.out.println("Orders fetched from mongo template are :=> ");
        orderList.forEach(System.out::println);
    }

    // this is how dynamic query is implemented in the service layer
    // public List<OrderEntity> searchOrders(OrderSearchCriteria searchCriteria) {
    // Query query = new Query();

    // if (searchCriteria.getStatus() != null) {
    // query.addCriteria(Criteria.where("status")
    // .is(searchCriteria.getStatus()));
    // }

    // if (searchCriteria.getMinPrice() != null) {
    // query.addCriteria(Criteria.where("totalPrice")
    // .gte(searchCriteria.getMinPrice()));
    // }

    // if (searchCriteria.getMaxPrice() != null) {
    // query.addCriteria(Criteria.where("totalPrice")
    // .lte(searchCriteria.getMaxPrice()));
    // }

    // if (searchCriteria.getCity() != null) {
    // query.addCriteria(Criteria.where("address.city")
    // .is(searchCriteria.getCity()));
    // }

    // if (searchCriteria.getDateFrom() != null) {
    // query.addCriteria(Criteria.where("createdAt")
    // .gte(searchCriteria.getDateFrom()));
    // }

    // // Add sorting
    // if (searchCriteria.getSortBy() != null) {
    // Sort.Direction direction = searchCriteria.isAscending() ?
    // Sort.Direction.ASC : Sort.Direction.DESC;
    // query.with(Sort.by(direction, searchCriteria.getSortBy()));
    // }

    // // Add pagination
    // if (searchCriteria.getPage() != null && searchCriteria.getSize() != null) {
    // Pageable pageable = PageRequest.of(
    // searchCriteria.getPage(),
    // searchCriteria.getSize()
    // );
    // query.with(pageable);
    // }

    // return mongoTemplate.find(query, OrderEntity.class);
    // }

    // querying embedded document
    @Test
    void queryEmbeddedDocument() {
        // Find orders in specific cities
        Query query = new Query(
                Criteria.where("address.city").in("Mumbai", "Delhi", "Bangalore"));

        List<OrderEntity> orders = mongoTemplate.find(query, OrderEntity.class);

        // Find orders with specific zip code pattern
        Query zipQuery = new Query(
                Criteria.where("address.zipCode").regex("^560.*")); // regex-> regular expressions , like verifying is
                                                                    // email is of the form @....

        List<OrderEntity> bangaloreOrders = mongoTemplate.find(zipQuery, OrderEntity.class);
    }

    @Test
    void queryWithDBRef() {
        // First, find the product
        ProductEntity product = mongoTemplate.findOne(
                Query.query(Criteria.where("name").is("Gaming Laptop")),
                ProductEntity.class);

        // Then query orders containing this product
        Query query = new Query(
                Criteria.where("products.$id").is(new ObjectId(product.getId())));

        List<OrderEntity> orders = mongoTemplate.find(query, OrderEntity.class);
    }

    // update
    // @Test
    // void updateSingleDocument() {
    // Query query = new Query(Criteria.where("id").is(orderId));

    // Update update = new Update()
    // .set("status", "shipped")
    // .inc("quantity", 1)
    // .currentDate("updatedAt");

    // UpdateResult result = mongoTemplate.updateFirst(query, update, Order.class);

    // assertEquals(1, result.getModifiedCount());
    // }

    // bulk updates
    // @Test
    // void bulkUpdate() {
    // Query query = new Query(
    // Criteria.where("status").is("pending")
    // .and("createdAt").lt(LocalDateTime.now().minusDays(7))
    // );

    // Update update = new Update()
    // .set("status", "cancelled")
    // .set("cancellationReason", "Order timeout");

    // UpdateResult result = mongoTemplate.updateMulti(query, update, Order.class);

    // System.out.println("Updated " + result.getModifiedCount() + " orders");
    // }

    // create or update in one operation
    // @Test
    // void upsertOperation() {
    // Query query = new Query(Criteria.where("id").is("special-order-123"));

    // Update update = new Update()
    // .set("status", "vip")
    // .set("updatedAt" , new Date())
    // .setOnInsert("createdAt", LocalDateTime.now())
    // .inc("updateCount", 1);

    // UpdateResult result = mongoTemplate.upsert(query, update, Order.class);

    // if (result.getUpsertedId() != null) {
    // System.out.println("Created new order");
    // } else {
    // System.out.println("Updated existing order");
    // }
    // }


    //custom queryy
    // @Test
    // void nativeMongoQuery() {
    //     String jsonQuery = "{ 'status': 'pending', " +
    //             "'$or': [ " +
    //             "{ 'totalPrice': { '$gte': 100 } }, " +
    //             "{ 'quantity': { '$gt': 5 } } " +
    //             "] }";

    //     BasicQuery query = new BasicQuery(jsonQuery);
    //     List<Order> orders = mongoTemplate.find(query, Order.class);
    // }

}
