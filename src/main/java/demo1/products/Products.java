/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package demo1.products;

/**
 *
 * @author sibusiso mdaka 26101549
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Products {

    Scanner input = new Scanner(System.in);

    ArrayList<Product> products = new ArrayList<Product>();

    public static void main(String[] args) {

        Products product = new Products();

        product.DisplayMenu();
    }

    public void DisplayMenu() {

        int choice = 0;

        while (choice != 6) {

            System.out.println();
            System.out.println("EXTREME IT PRODUCTS");
            System.out.println("===================");

            System.out.println("1. Capture a new product");
            System.out.println("2. Search for a product");
            System.out.println("3. Update a product");
            System.out.println("4. Delete a product");
            System.out.println("5. Print report");
            System.out.println("6. Exit application");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    CaptureProduct();
                    break;

                case 2:
                    SearchProduct();
                    break;

                case 3:
                    UpdateProduct();
                    break;

                case 4:
                    DeleteProduct();
                    break;

                case 5:
                    PrintReport();
                    break;

                case 6:
                    ExitApplication();
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public void CaptureProduct() {

        System.out.println();
        System.out.println("CAPTURE A NEW PRODUCT");
        System.out.println("=====================");

        System.out.print("Enter product code: ");
        String code = input.nextLine();

        System.out.print("Enter product name: ");
        String name = input.nextLine();

        int category = 0;

        while (category < 1 || category > 5) {

            System.out.println();
            System.out.println("Select product category:");
            System.out.println("1. Desktop Computer");
            System.out.println("2. Laptop");
            System.out.println("3. Tablet");
            System.out.println("4. Printer");
            System.out.println("5. Gaming Console");

            System.out.print("Enter category: ");
            category = input.nextInt();
            input.nextLine();

            if (category < 1 || category > 5) {
                System.out.println("Invalid category. Please try again.");
            }
        }

        String categoryName = "";

        switch (category) {

            case 1:
                categoryName = "Desktop Computer";
                break;

            case 2:
                categoryName = "Laptop";
                break;

            case 3:
                categoryName = "Tablet";
                break;

            case 4:
                categoryName = "Printer";
                break;

            case 5:
                categoryName = "Gaming Console";
                break;
        }

        System.out.print("Enter 1 for six months warranty or any other key for two years: ");
        String warrantyChoice = input.nextLine();

        String warranty;

        if (warrantyChoice.equals("1")) {
            warranty = "6 months";
        } else {
            warranty = "2 years";
        }

        System.out.print("Enter price: ");
        double price = input.nextDouble();

        System.out.print("Enter stock level: ");
        int stock = input.nextInt();
        input.nextLine();

        System.out.print("Enter supplier: ");
        String supplier = input.nextLine();

        Product newProduct = new Product();

        newProduct.setCode(code);
        newProduct.setName(name);
        newProduct.setCategory(categoryName);
        newProduct.setWarranty(warranty);
        newProduct.setPrice(price);
        newProduct.setStock(stock);
        newProduct.setSupplier(supplier);

        products.add(newProduct);

        System.out.println();
        System.out.println("Product details have been saved successfully.");
    }

    public void SearchProduct() {

        System.out.println();
        System.out.println("SEARCH PRODUCT");

        System.out.print("Enter product code: ");
        String code = input.nextLine();

        boolean found = false;

        for (Product product : products) {

            if (product.getCode().equalsIgnoreCase(code)) {

                System.out.println();
                System.out.println("Product found.");

                DisplayProduct(product);

                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("Product cannot be located.");
        }
    }

    public void UpdateProduct() {

        System.out.println();
        System.out.println("UPDATE PRODUCT");

        System.out.print("Enter product code: ");
        String code = input.nextLine();

        Product productToUpdate = null;

        for (Product product : products) {

            if (product.getCode().equalsIgnoreCase(code)) {

                productToUpdate = product;
                break;
            }
        }

        if (productToUpdate == null) {

            System.out.println("Product cannot be located.");

        } else {

            System.out.print("Update warranty? (y/n): ");
            String answer = input.nextLine();

            if (answer.equalsIgnoreCase("y")) {

                System.out.print(
                        "Enter 1 for six months or any other key for two years: "
                );

                String warrantyChoice = input.nextLine();

                if (warrantyChoice.equals("1")) {
                    productToUpdate.setWarranty("6 months");
                } else {
                    productToUpdate.setWarranty("2 years");
                }
            }

            System.out.print("Update price? (y/n): ");
            answer = input.nextLine();

            if (answer.equalsIgnoreCase("y")) {

                System.out.print("Enter new price: ");
                double price = input.nextDouble();

                productToUpdate.setPrice(price);
                input.nextLine();
            }

            System.out.print("Update stock level? (y/n): ");
            answer = input.nextLine();

            if (answer.equalsIgnoreCase("y")) {

                System.out.print("Enter new stock level: ");
                int stock = input.nextInt();

                productToUpdate.setStock(stock);
                input.nextLine();
            }

            System.out.println("Product details have been updated.");
        }
    }

    public void DeleteProduct() {

        System.out.println();
        System.out.println("DELETE PRODUCT");

        System.out.print("Enter product code: ");
        String code = input.nextLine();

        Product productToDelete = null;

        for (Product product : products) {

            if (product.getCode().equalsIgnoreCase(code)) {

                productToDelete = product;
                break;
            }
        }

        if (productToDelete == null) {

            System.out.println("Product cannot be located.");

        } else {

            DisplayProduct(productToDelete);

            System.out.print("Are you sure you want to delete this product? (y/n): ");
            String answer = input.nextLine();

            if (answer.equalsIgnoreCase("y")) {

                products.remove(productToDelete);

                System.out.println("Product deleted successfully.");

            } else {

                System.out.println("Product was not deleted.");
            }
        }
    }

    public void PrintReport() {

        System.out.println();
        System.out.println("PRODUCT REPORT");
        System.out.println("==============");

        if (products.size() == 0) {

            System.out.println("No products available.");

        } else {

            int number = 1;

            for (Product product : products) {

                System.out.println();
                System.out.println("PRODUCT " + number);
                System.out.println("----------------");

                DisplayProduct(product);

                number++;
            }
        }
    }

    public void DisplayProduct(Product product) {

        System.out.println("Product code: " + product.getCode());
        System.out.println("Product name: " + product.getName());
        System.out.println("Product category: " + product.getCategory());
        System.out.println("Product warranty: " + product.getWarranty());
        System.out.println("Product price: R" + product.getPrice());
        System.out.println("Product stock level: " + product.getStock());
        System.out.println("Product supplier: " + product.getSupplier());
    }

    public void ExitApplication() {

        System.out.println();
        System.out.println("Thank you for using Extreme IT Products.");
        System.out.println("Goodbye.");
    }

    class Product {

        private String code;
        private String name;
        private String category;
        private String warranty;
        private double price;
        private int stock;
        private String supplier;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public String getWarranty() {
            return warranty;
        }

        public void setWarranty(String warranty) {
            this.warranty = warranty;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getStock() {
            return stock;
        }
        public void setStock(int stock) {
            this.stock = stock;
        }
        public String getSupplier() {
            return supplier;
        }
        public void setSupplier(String supplier) {
            this.supplier = supplier;
        }
    }
}

