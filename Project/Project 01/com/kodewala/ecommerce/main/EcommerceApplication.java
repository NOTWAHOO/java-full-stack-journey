package com.kodewala.ecommerce.main;

import com.kodewala.ecommerce.exception.*;
import com.kodewala.ecommerce.model.*;
import com.kodewala.ecommerce.service.EcommerceService;

import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class EcommerceApplication {
    private static final Scanner sc = new Scanner(System.in);
    private static final EcommerceService service = new EcommerceService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== E-COMMERCE MANAGEMENT SYSTEM ===");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    adminMenu();
                    break;
                case 2:
                    customerMenu();
                    break;
                case 3:
                    System.out.println("Thank you for using the application. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // ==================== ADMIN MENU ====================

    private static void adminMenu() {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. View Customers");
            System.out.println("7. View All Orders");
            System.out.println("8. Exit to Main Menu");
            System.out.print("Enter choice: ");

            int choice = readInt();
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Category: ");
                        String cat = sc.nextLine();
                        System.out.print("Brand: ");
                        String brand = sc.nextLine();
                        System.out.print("Price: ");
                        double price = readDouble();
                        System.out.print("Quantity: ");
                        int qty = readInt();
                        Product added = service.addProduct(name, cat, brand, price, qty);
                        System.out.println("Added: " + added);
                        break;

                    case 2:
                        printProducts(service.getAllProducts());
                        break;

                    case 3:
                        searchProductMenu();
                        break;

                    case 4:
                        System.out.print("Enter Product ID to update: ");
                        int upId = readInt();
                        System.out.print("New Name: ");
                        String uName = sc.nextLine();
                        System.out.print("New Category: ");
                        String uCat = sc.nextLine();
                        System.out.print("New Brand: ");
                        String uBrand = sc.nextLine();
                        System.out.print("New Price: ");
                        double uPrice = readDouble();
                        System.out.print("New Quantity: ");
                        int uQty = readInt();
                        service.updateProduct(upId, uName, uCat, uBrand, uPrice, uQty);
                        System.out.println("Product updated successfully.");
                        break;

                    case 5:
                        System.out.print("Enter Product ID to delete: ");
                        service.deleteProduct(readInt());
                        System.out.println("Product deleted successfully.");
                        break;

                    case 6:
                        Collection<Customer> allCustomers = service.getAllCustomers();
                        if (allCustomers.isEmpty()) {
                            System.out.println("No customers registered yet.");
                        } else {
                            for (Customer c : allCustomers) {
                                System.out.println(c);
                            }
                        }
                        break;

                    case 7:
                        printOrders(service.getAllOrders());
                        break;

                    case 8:
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ==================== CUSTOMER MENU ====================

    private static void customerMenu() {
        Customer loggedIn = null;

        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---" +
                    (loggedIn != null ? " (Logged in as: " + loggedIn.getName() + " | ID: " + loggedIn.getCustomerId() + ")" : ""));
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. View Products");
            System.out.println("4. Search Product");
            System.out.println("5. Add Product to Cart");
            System.out.println("6. View Cart");
            System.out.println("7. Remove Product from Cart");
            System.out.println("8. Place Order");
            System.out.println("9. View My Orders");
            System.out.println("10. Cancel Order");
            System.out.println("11. Logout / Back");
            System.out.print("Enter choice: ");

            int choice = readInt();
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Mobile: ");
                        String mobile = sc.nextLine();
                        System.out.print("Address: ");
                        String address = sc.nextLine();
                        Customer c = service.registerCustomer(name, email, mobile, address);
                        System.out.println("Registration successful! Your Customer ID is: " + c.getCustomerId());
                        loggedIn = c;
                        break;

                    case 2:
                        System.out.print("Enter Customer ID: ");
                        loggedIn = service.getCustomerById(readInt());
                        System.out.println("Welcome back, " + loggedIn.getName() + "!");
                        break;

                    case 3:
                        printProducts(service.getAllProducts());
                        break;

                    case 4:
                        searchProductMenu();
                        break;

                    case 5:
                        if (!ensureLoggedIn(loggedIn)) break;
                        System.out.print("Product ID: ");
                        int pId = readInt();
                        System.out.print("Quantity: ");
                        int qty = readInt();
                        service.addToCart(loggedIn.getCustomerId(), pId, qty);
                        System.out.println("Added to cart.");
                        break;

                    case 6:
                        if (!ensureLoggedIn(loggedIn)) break;
                        List<CartItem> cart = service.getCart(loggedIn.getCustomerId());
                        if (cart.isEmpty()) {
                            System.out.println("Your cart is empty.");
                        } else {
                            for (CartItem item : cart) {
                                System.out.println(item);
                            }
                            System.out.printf("Total Cart Value: ₹%.2f%n", service.calculateCartTotal(loggedIn.getCustomerId()));
                            System.out.println("Options: (1) Increase Qty (2) Decrease Qty (3) Clear Cart (0) Back");
                            int cartChoice = readInt();
                            if (cartChoice == 1 || cartChoice == 2) {
                                System.out.print("Product ID: ");
                                int cPid = readInt();
                                service.updateCartItemQuantity(loggedIn.getCustomerId(), cPid, cartChoice == 1 ? 1 : -1);
                                System.out.println("Cart updated.");
                            } else if (cartChoice == 3) {
                                service.clearCart(loggedIn.getCustomerId());
                                System.out.println("Cart cleared.");
                            }
                        }
                        break;

                    case 7:
                        if (!ensureLoggedIn(loggedIn)) break;
                        System.out.print("Product ID to remove: ");
                        service.removeFromCart(loggedIn.getCustomerId(), readInt());
                        System.out.println("Removed from cart.");
                        break;

                    case 8:
                        if (!ensureLoggedIn(loggedIn)) break;
                        Order order = service.placeOrder(loggedIn.getCustomerId());
                        System.out.println("Order placed successfully!");
                        System.out.println(order);
                        break;

                    case 9:
                        if (!ensureLoggedIn(loggedIn)) break;
                        printOrders(service.getOrdersByCustomer(loggedIn.getCustomerId()));
                        break;

                    case 10:
                        if (!ensureLoggedIn(loggedIn)) break;
                        System.out.print("Enter Order ID to cancel: ");
                        service.cancelOrder(loggedIn.getCustomerId(), readInt());
                        System.out.println("Order cancelled and stock restored.");
                        break;

                    case 11:
                        System.out.println("Logged out.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ==================== HELPERS ====================

    private static void searchProductMenu() {
        System.out.println("\nSearch by: 1. Name  2. Category  3. Brand  4. Price Range  5. Sort by Price");
        int sChoice = readInt();
        switch (sChoice) {
            case 1:
                System.out.print("Enter product name keyword: ");
                printProducts(service.searchByName(sc.nextLine()));
                break;
            case 2:
                System.out.println("Available categories: " + service.getAvailableCategories());
                System.out.print("Enter category: ");
                printProducts(service.searchByCategory(sc.nextLine()));
                break;
            case 3:
                System.out.print("Enter brand: ");
                printProducts(service.searchByBrand(sc.nextLine()));
                break;
            case 4:
                System.out.print("Min price: ");
                double min = readDouble();
                System.out.print("Max price: ");
                double max = readDouble();
                printProducts(service.searchByPriceRange(min, max));
                break;
            case 5:
                System.out.print("Sort: (1) Low to High  (2) High to Low: ");
                printProducts(service.getProductsSortedByPrice(readInt() == 1));
                break;
            default:
                System.out.println("Invalid search option.");
        }
    }

    private static boolean ensureLoggedIn(Customer c) {
        if (c == null) {
            System.out.println("Please register or login first.");
            return false;
        }
        return true;
    }

    private static void printProducts(List<Product> list) {
        if (list.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        for (Product p : list) {
            System.out.println(p);
        }
    }

    private static void printOrders(List<Order> list) {
        if (list.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        for (Order o : list) {
            System.out.println(o);
            for (CartItem item : o.getItems()) {
                System.out.println("   -> " + item);
            }
        }
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid decimal number: ");
            }
        }
    }
}