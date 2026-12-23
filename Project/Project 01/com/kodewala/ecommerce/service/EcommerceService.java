package com.kodewala.ecommerce.service;

import com.kodewala.ecommerce.exception.*;
import com.kodewala.ecommerce.model.*;

import java.time.LocalDate;
import java.util.*;

public class EcommerceService {
    private List<Product> products = new ArrayList<>();
    private Map<Integer, Customer> customers = new HashMap<>();
    private Map<Integer, List<CartItem>> carts = new HashMap<>();
    private List<Order> orders = new ArrayList<>();
    private Set<String> categories = new HashSet<>(); // Tracks unique categories

    private int nextProductId = 101;
    private int nextCustomerId = 1001;
    private int nextOrderId = 5001;

    public EcommerceService() {
        seedSampleData();
    }

    private void seedSampleData() {
        addProduct("iPhone 16", "Electronics", "Apple", 79900, 10);
        addProduct("Galaxy S24", "Electronics", "Samsung", 69999, 8);
        addProduct("Nike Air Max", "Footwear", "Nike", 8995, 15);
        addProduct("Sony WH-1000XM5", "Audio", "Sony", 29990, 5);
    }

    // ==================== PRODUCT MANAGEMENT (ADMIN) ====================

    public Product addProduct(String name, String category, String brand, double price, int quantity) {
        Product product = new Product(nextProductId++, name, category, brand, price, quantity);
        products.add(product);
        categories.add(category.toLowerCase());
        return product;
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product findProductById(int productId) throws ProductNotFoundException {
        for (Product p : products) {
            if (p.getProductId() == productId) {
                return p;
            }
        }
        throw new ProductNotFoundException("ProductNotFoundException: Product with ID " + productId + " does not exist.");
    }

    public void updateProduct(int productId, String name, String category, String brand, double price, int quantity)
            throws ProductNotFoundException, InvalidQuantityException {
        if (quantity < 0) {
            throw new InvalidQuantityException("Quantity cannot be negative.");
        }
        Product p = findProductById(productId);
        p.setName(name);
        p.setCategory(category);
        p.setBrand(brand);
        p.setPrice(price);
        p.setQuantity(quantity);
        categories.add(category.toLowerCase());
    }

    public void deleteProduct(int productId) throws ProductNotFoundException {
        Product p = findProductById(productId);
        products.remove(p);
    }

    // ==================== PRODUCT SEARCH (NO STREAMS) ====================

    public List<Product> searchByName(String keyword) {
        List<Product> result = new ArrayList<>();
        String lower = keyword.toLowerCase();
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(lower)) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Product> searchByCategory(String category) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Product> searchByBrand(String brand) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getBrand().equalsIgnoreCase(brand)) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Product> searchByPriceRange(double minPrice, double maxPrice) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getPrice() >= minPrice && p.getPrice() <= maxPrice) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Product> getProductsSortedByPrice(boolean ascending) {
        List<Product> sorted = new ArrayList<>(products);
        Collections.sort(sorted, new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                if (ascending) {
                    return Double.compare(p1.getPrice(), p2.getPrice());
                } else {
                    return Double.compare(p2.getPrice(), p1.getPrice());
                }
            }
        });
        return sorted;
    }

    public Set<String> getAvailableCategories() {
        return categories;
    }

    // ==================== CUSTOMER MANAGEMENT ====================

    public Customer registerCustomer(String name, String email, String mobile, String address) {
        Customer customer = new Customer(nextCustomerId++, name, email, mobile, address);
        customers.put(customer.getCustomerId(), customer);
        carts.put(customer.getCustomerId(), new ArrayList<CartItem>());
        return customer;
    }

    public Customer getCustomerById(int customerId) throws CustomerNotFoundException {
        Customer c = customers.get(customerId);
        if (c == null) {
            throw new CustomerNotFoundException("CustomerNotFoundException: Customer with ID " + customerId + " not found.");
        }
        return c;
    }

    public void updateCustomerAddress(int customerId, String newAddress) throws CustomerNotFoundException {
        Customer c = getCustomerById(customerId);
        c.setAddress(newAddress);
    }

    public Collection<Customer> getAllCustomers() {
        return customers.values();
    }

    // ==================== SHOPPING CART ====================

    public List<CartItem> getCart(int customerId) {
        List<CartItem> cart = carts.get(customerId);
        if (cart == null) {
            cart = new ArrayList<>();
            carts.put(customerId, cart);
        }
        return cart;
    }

    public void addToCart(int customerId, int productId, int quantity)
            throws ProductNotFoundException, InvalidQuantityException, InsufficientStockException {
        if (quantity <= 0) {
            throw new InvalidQuantityException("Quantity must be greater than zero.");
        }
        Product product = findProductById(productId);
        List<CartItem> cart = getCart(customerId);

        CartItem existing = null;
        for (CartItem item : cart) {
            if (item.getProductId() == productId) {
                existing = item;
                break;
            }
        }

        int newTotalQty = (existing == null) ? quantity : existing.getQuantity() + quantity;
        if (newTotalQty > product.getQuantity()) {
            throw new InsufficientStockException("Insufficient stock for " + product.getName() +
                    ". Available: " + product.getQuantity());
        }

        if (existing == null) {
            cart.add(new CartItem(product.getProductId(), product.getName(), product.getPrice(), quantity));
        } else {
            existing.setQuantity(newTotalQty);
        }
    }

    public void updateCartItemQuantity(int customerId, int productId, int delta)
            throws ProductNotFoundException, InvalidQuantityException, InsufficientStockException {
        List<CartItem> cart = getCart(customerId);
        CartItem target = null;
        for (CartItem item : cart) {
            if (item.getProductId() == productId) {
                target = item;
                break;
            }
        }
        if (target == null) {
            throw new ProductNotFoundException("Product ID " + productId + " is not in your cart.");
        }

        int updatedQty = target.getQuantity() + delta;
        if (updatedQty <= 0) {
            cart.remove(target);
            return;
        }

        Product product = findProductById(productId);
        if (updatedQty > product.getQuantity()) {
            throw new InsufficientStockException("Only " + product.getQuantity() + " units available in stock.");
        }
        target.setQuantity(updatedQty);
    }

    public void removeFromCart(int customerId, int productId) throws ProductNotFoundException {
        List<CartItem> cart = getCart(customerId);
        Iterator<CartItem> it = cart.iterator();
        while (it.hasNext()) {
            if (it.next().getProductId() == productId) {
                it.remove();
                return;
            }
        }
        throw new ProductNotFoundException("Product ID " + productId + " not found in cart.");
    }

    public double calculateCartTotal(int customerId) {
        double total = 0.0;
        for (CartItem item : getCart(customerId)) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public void clearCart(int customerId) {
        getCart(customerId).clear();
    }

    // ==================== ORDER & INVENTORY MANAGEMENT ====================

    public Order placeOrder(int customerId)
            throws InvalidOrderException, ProductNotFoundException, InsufficientStockException {
        List<CartItem> cart = getCart(customerId);
        if (cart.isEmpty()) {
            throw new InvalidOrderException("Your cart is empty. Add products before placing an order.");
        }

        // First validate stock for every item
        for (CartItem item : cart) {
            Product product = findProductById(item.getProductId());
            if (item.getQuantity() > product.getQuantity()) {
                throw new InsufficientStockException("Insufficient stock for " + product.getName() +
                        ". Available: " + product.getQuantity());
            }
        }

        // Deduct inventory
        for (CartItem item : cart) {
            Product product = findProductById(item.getProductId());
            product.setQuantity(product.getQuantity() - item.getQuantity());
        }

        List<CartItem> orderItems = new ArrayList<>();
        for (CartItem item : cart) {
            orderItems.add(new CartItem(item.getProductId(), item.getProductName(), item.getPrice(), item.getQuantity()));
        }

        double totalAmount = calculateCartTotal(customerId);
        Order order = new Order(nextOrderId++, customerId, orderItems, totalAmount, OrderStatus.PLACED, LocalDate.now());
        orders.add(order);
        clearCart(customerId);
        return order;
    }

    public List<Order> getOrdersByCustomer(int customerId) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (o.getCustomerId() == customerId) {
                result.add(o);
            }
        }
        return result;
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public void cancelOrder(int customerId, int orderId) throws InvalidOrderException {
        Order target = null;
        for (Order o : orders) {
            if (o.getOrderId() == orderId && o.getCustomerId() == customerId) {
                target = o;
                break;
            }
        }
        if (target == null) {
            throw new InvalidOrderException("Order ID " + orderId + " not found for this customer.");
        }
        if (target.getOrderStatus() == OrderStatus.CANCELLED) {
            throw new InvalidOrderException("Order ID " + orderId + " is already cancelled.");
        }
        if (target.getOrderStatus() == OrderStatus.DELIVERED || target.getOrderStatus() == OrderStatus.SHIPPED) {
            throw new InvalidOrderException("Cannot cancel an order that is already " + target.getOrderStatus());
        }

        // Restore inventory
        for (CartItem item : target.getItems()) {
            try {
                Product p = findProductById(item.getProductId());
                p.setQuantity(p.getQuantity() + item.getQuantity());
            } catch (ProductNotFoundException e) {
                // Product may have been deleted by admin; skip restoring stock
            }
        }
        target.setOrderStatus(OrderStatus.CANCELLED);
    }
}