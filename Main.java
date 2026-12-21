
import java.util.Scanner;

// ==========================================
// RUSHREADY - CAMPUS CANTEEN STOCK CONSOLE
// Java 25 Mini Project
// ==========================================

void main() {

    // Scanner object for taking user input
    Scanner sc = new Scanner(System.in);

    // Product names
    String[] items = {
        "Samosa", "Tea", "Sandwich",
        "Juice", "Noodles", "Cold Coffee"
    };

    // Product prices
    int[] prices = {15, 10, 40, 30, 35, 50};

    // Available stock of products
    int[] stock = {40, 60, 15, 20, 25, 10};

    // Store quantity of products sold
    int[] sold = new int[items.length];

    // Store revenue earned from each product
    int[] revenue = new int[items.length];

    // Store a maximum of 50 customer bills
    int[] bills = new int[50];

    // One-element array to update bill count inside methods
    int[] billCount = {0};

    // Control variable for the menu
    boolean running = true;

    // Main menu loop
    while (running) {

        // Display all menu options
        displayMenu();

        // Take menu choice from user
        int choice = readNumber(sc, "Enter your choice: ", 1, 10);

        // Perform action based on choice
        switch (choice) {

            case 1:
                // Display available stock
                displayStock(items, prices, stock);
                break;

            case 2:
                // Sell product and save customer bill
                sellItem(sc, items, prices, stock,
                         sold, revenue, bills, billCount);
                break;

            case 3:
                // Add new stock
                restockItem(sc, items, stock);
                break;

            case 4:
                // Clear leftover newline before reading product name
                sc.nextLine();

                // Search for a product
                searchItem(sc, items, prices, stock);
                break;

            case 5:
                // Display products with low stock
                lowStockAlert(items, stock);
                break;

            case 6:
                // Display daily sales report
                displayReport(items, sold, revenue);
                break;

            case 7:
                // Display products ranked by revenue
                revenueRanking(items, revenue);
                break;

            case 8:
                // Display bill book statistics
                displayBillBook(bills, billCount);
                break;

            case 9:
                // Start RushReady stock prediction
                rushPlanner(sc, items, sold, stock);
                break;

            case 10: {

                // Calculate total revenue before exiting
                int dayRevenue = 0;

                for (int i = 0; i < revenue.length; i++) {
                    dayRevenue += revenue[i];
                }

                IO.println("\n===== DAY SUMMARY =====");
                IO.println("Total Revenue: Rs. " + dayRevenue);
                IO.println("Thank you for using RushReady!");

                // Stop the menu loop
                running = false;
                break;
            }
        }
    }

    // Close Scanner after program finishes
    sc.close();
}


// ==========================================
// METHOD 1 - DISPLAY MENU
// ==========================================

void displayMenu() {

    IO.println("\n========== RUSHREADY ==========");

    IO.println("1. View Stock");
    IO.println("2. Sell Item");
    IO.println("3. Restock Item");
    IO.println("4. Search Item");
    IO.println("5. Low Stock Alert");
    IO.println("6. Sales Report");
    IO.println("7. Revenue Ranking");
    IO.println("8. Bill Book");
    IO.println("9. RushReady Planner");
    IO.println("10. Exit");

    IO.println("===============================");
}


// ==========================================
// METHOD 2 - READ NUMBER
// ==========================================

// This method accepts only integer input
int readNumber(Scanner sc, String message) {

    while (true) {

        // Display input message
        IO.print(message);

        // Check whether the entered value is an integer
        if (sc.hasNextInt()) {

            // Read and return integer input
            return sc.nextInt();

        } else {

            // Remove invalid input
            sc.next();

            IO.println("Please enter a valid whole number.");
        }
    }
}


// This overloaded method also checks the allowed range
int readNumber(
    Scanner sc,
    String message,
    int min,
    int max
) {

    while (true) {

        // Read an integer using the first readNumber method
        int number = readNumber(sc, message);

        // Check whether number is within the allowed range
        if (number >= min && number <= max) {

            return number;

        } else {

            IO.println(
                "Invalid input. Enter a number between "
                + min + " and " + max + "."
            );
        }
    }
}


// ==========================================
// METHOD 3 - DISPLAY STOCK
// ==========================================

void displayStock(String[] items, int[] prices, int[] stock) {

    IO.println("\n========== AVAILABLE STOCK ==========");

    // Display every product
    for (int i = 0; i < items.length; i++) {

        IO.println(
            (i + 1) + ". " + items[i]
            + " | Price: Rs. " + prices[i]
            + " | Stock: " + stock[i]
        );
    }
}


// ==========================================
// METHOD 4 - CALCULATE BILL
// ==========================================

int calculateBill(int price, int quantity) {

    // Calculate original bill amount
    int bill = price * quantity;

    // Apply 10% discount on bills of Rs. 200 or more
    if (bill >= 200) {

        // Calculate discount amount
        int discount = bill * 10 / 100;

        // Subtract discount from original bill
        bill = bill - discount;

        IO.println("Discount Applied: Rs. " + discount);
    }

    // Return final bill
    return bill;
}


// ==========================================
// METHOD 5 - SELL ITEM
// ==========================================

void sellItem(
    Scanner sc,
    String[] items,
    int[] prices,
    int[] stock,
    int[] sold,
    int[] revenue,
    int[] bills,
    int[] billCount
) {

    IO.println("\n========== SELL ITEM ==========");

    // Display current stock
    displayStock(items, prices, stock);

    // Take product number within the valid range
    int itemNo = readNumber(
        sc,
        "Enter item number (1-" + items.length + "): ",
        1,
        items.length
    );

    // Convert item number into array index
    int index = itemNo - 1;

    // Check whether product is available
    if (stock[index] == 0) {

        IO.println("This product is OUT OF STOCK.");

        return;
    }

    // Take quantity within available stock range
    int quantity = readNumber(
        sc,
        "Enter quantity: ",
        1,
        stock[index]
    );

    // Calculate final bill after discount
    int bill = calculateBill(prices[index], quantity);

    // Update remaining stock
    stock[index] = stock[index] - quantity;

    // Update quantity sold
    sold[index] = sold[index] + quantity;

    // Update revenue earned from this product
    revenue[index] = revenue[index] + bill;

    // Save bill in bill book if space is available
    if (billCount[0] < bills.length) {

        bills[billCount[0]] = bill;

        // Increase bill counter
        billCount[0]++;

    } else {

        IO.println("Bill book is full. Bill not saved.");
    }

    // Display sale details
    IO.println("\nSale completed successfully!");

    IO.println("Product: " + items[index]);
    IO.println("Quantity: " + quantity);
    IO.println("Final Bill: Rs. " + bill);
    IO.println("Remaining Stock: " + stock[index]);
}


// ==========================================
// METHOD 6 - RESTOCK ITEM
// ==========================================

void restockItem(Scanner sc, String[] items, int[] stock) {

    IO.println("\n========== RESTOCK ITEM ==========");

    // Display available products
    for (int i = 0; i < items.length; i++) {

        IO.println(
            (i + 1) + ". " + items[i]
            + " | Stock: " + stock[i]
        );
    }

    // Take item number within the valid range
    int itemNo = readNumber(
        sc,
        "Enter item number (1-" + items.length + "): ",
        1,
        items.length
    );

    // Convert item number into index
    int index = itemNo - 1;

    // Take restock quantity
    int quantity = readNumber(
        sc,
        "Enter quantity to add (1-100): ",
        1,
        100
    );

    // Add new stock
    stock[index] = stock[index] + quantity;

    // Display updated stock
    IO.println("Stock updated successfully!");

    IO.println(items[index] + " New Stock: " + stock[index]);
}


// ==========================================
// METHOD 7 - FIND ITEM
// ==========================================

int findItem(String[] items, String name) {

    // Remove extra spaces from input
    name = name.trim();

    // Search through the product array
    for (int i = 0; i < items.length; i++) {

        // Compare without considering capital letters
        if (items[i].equalsIgnoreCase(name)) {

            // Return index if found
            return i;
        }
    }

    // Return -1 if product is not found
    return -1;
}


// ==========================================
// METHOD 8 - SEARCH ITEM
// ==========================================

void searchItem(
    Scanner sc,
    String[] items,
    int[] prices,
    int[] stock
) {

    IO.println("\n========== SEARCH ITEM ==========");

    // Take product name
    IO.print("Enter product name: ");

    String name = sc.nextLine();

    // Find product index
    int index = findItem(items, name);

    // Check whether product exists
    if (index != -1) {

        IO.println("Item found!");

        IO.println("Name: " + items[index]);
        IO.println("Price: Rs. " + prices[index]);
        IO.println("Stock: " + stock[index]);

    } else {

        IO.println("Item not found.");
    }
}


// ==========================================
// METHOD 9 - LOW STOCK ALERT
// ==========================================

void lowStockAlert(String[] items, int[] stock) {

    IO.println("\n========== LOW STOCK ALERT ==========");

    // Track whether a low-stock product is found
    boolean found = false;

    // Check every product
    for (int i = 0; i < items.length; i++) {

        // Check if stock is zero
        if (stock[i] == 0) {

            IO.println(items[i] + " - OUT OF STOCK");

            found = true;
        }

        // Check if stock is less than 10
        else if (stock[i] < 10) {

            IO.println(items[i] + " - Low Stock: " + stock[i]);

            found = true;
        }
    }

    // Display message if no low-stock product exists
    if (found == false) {

        IO.println("All products have sufficient stock.");
    }
}


// ==========================================
// METHOD 10 - FIND MAXIMUM INDEX
// ==========================================

int indexOfMax(int[] data) {

    // Assume first element is maximum
    int maxIndex = 0;

    // Compare remaining elements
    for (int i = 1; i < data.length; i++) {

        // Check whether current element is greater
        if (data[i] > data[maxIndex]) {

            // Update maximum index
            maxIndex = i;
        }
    }

    // Return index of maximum value
    return maxIndex;
}


// ==========================================
// METHOD 11 - SALES REPORT
// ==========================================

void displayReport(
    String[] items,
    int[] sold,
    int[] revenue
) {

    IO.println("\n========== DAILY SALES REPORT ==========");

    // Variables for total sales
    int totalUnits = 0;
    int totalRevenue = 0;

    // Calculate total units and revenue
    for (int i = 0; i < items.length; i++) {

        totalUnits = totalUnits + sold[i];

        totalRevenue = totalRevenue + revenue[i];
    }

    // Check whether any sale has happened
    if (totalUnits == 0) {

        IO.println("No sales yet.");

        return;
    }

    // Display total units and revenue
    IO.println("Total Units Sold: " + totalUnits);

    IO.println("Total Revenue: Rs. " + totalRevenue);

    // Find best-selling product
    int bestIndex = indexOfMax(sold);

    IO.println("Best Selling Product: " + items[bestIndex]);

    // Calculate average revenue per product
    double average = (double) totalRevenue / items.length;

    IO.println("Average Revenue Per Product: Rs. " + average);

    // Display products not sold
    IO.println("\nProducts Not Sold Today:");

    boolean notSold = false;

    for (int i = 0; i < items.length; i++) {

        if (sold[i] == 0) {

            IO.println(items[i]);

            notSold = true;
        }
    }

    // Display message if every product was sold
    if (notSold == false) {

        IO.println("All products were sold today.");
    }
}


// ==========================================
// METHOD 12 - REVENUE RANKING
// ==========================================

void revenueRanking(String[] items, int[] revenue) {

    IO.println("\n========== REVENUE RANKING ==========");

    // Create copies to protect original arrays
    int[] tempRevenue = revenue.clone();

    String[] tempItems = items.clone();

    // Sort revenue from highest to lowest
    for (int i = 0; i < tempRevenue.length - 1; i++) {

        for (int j = 0; j < tempRevenue.length - 1 - i; j++) {

            // Compare adjacent revenue values
            if (tempRevenue[j] < tempRevenue[j + 1]) {

                // Swap revenue values
                int temp = tempRevenue[j];

                tempRevenue[j] = tempRevenue[j + 1];

                tempRevenue[j + 1] = temp;

                // Swap matching product names
                String tempName = tempItems[j];

                tempItems[j] = tempItems[j + 1];

                tempItems[j + 1] = tempName;
            }
        }
    }

    // Display sorted products
    for (int i = 0; i < tempRevenue.length; i++) {

        IO.println(
            (i + 1) + ". " + tempItems[i]
            + " - Rs. " + tempRevenue[i]
        );
    }
}


// ==========================================
// METHOD 13 - BILL BOOK
// ==========================================

void displayBillBook(int[] bills, int[] billCount) {

    IO.println("\n========== BILL BOOK ==========");

    // Check whether bills exist
    if (billCount[0] == 0) {

        IO.println("No bills recorded.");

        return;
    }

    // Assume first bill is highest
    int highestBill = bills[0];

    // Store total bill amount
    int total = 0;

    // Calculate total and highest bill
    for (int i = 0; i < billCount[0]; i++) {

        total = total + bills[i];

        // Find highest bill
        if (bills[i] > highestBill) {

            highestBill = bills[i];
        }
    }

    // Calculate average bill
    double average = (double) total / billCount[0];

    // Count bills above average
    int aboveAverage = 0;

    for (int i = 0; i < billCount[0]; i++) {

        if (bills[i] > average) {

            aboveAverage++;
        }
    }

    // Display bill statistics
    IO.println("Number of Bills: " + billCount[0]);

    IO.println("Highest Bill: Rs. " + highestBill);

    IO.println("Average Bill: Rs. " + average);

    IO.println("Bills Above Average: " + aboveAverage);
}


// ==========================================
// METHOD 14 - RUSHREADY PLANNER
// ==========================================

void rushPlanner(
    Scanner sc,
    String[] items,
    int[] sold,
    int[] stock
) {

    IO.println("\n========== RUSHREADY PLANNER ==========");

    // Take expected rush percentage
    int rush = readNumber(
        sc,
        "Enter expected rush percentage: ",
        0,
        Integer.MAX_VALUE
    );

    // Track whether any shortage exists
    boolean shortageFound = false;

    // Check all products
    for (int i = 0; i < items.length; i++) {

        // Calculate required quantity for expected rush
        // Use long to reduce the risk of integer overflow
        long need = (long) sold[i] * (100L + rush) / 100;

        // Compare required quantity with available stock
        if (need > stock[i]) {

            // Calculate shortage
            long shortage = need - stock[i];

            IO.println(
                items[i]
                + " - Need: " + need
                + ", Available: " + stock[i]
                + ", Shortage: " + shortage
            );

            shortageFound = true;
        }
    }

    // Display message if stock is sufficient
    if (shortageFound == false) {

        IO.println("All products have sufficient stock for the expected rush.");
    }

    IO.println("Rush planning completed.");
}
