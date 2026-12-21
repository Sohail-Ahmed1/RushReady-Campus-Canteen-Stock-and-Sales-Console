# RushReady – Campus Canteen Stock and Sales Console

## 1. Problem Solved

RushReady is a Java 25 console-based application designed to manage a campus canteen's stock, sales, bills, and daily revenue.

It helps the canteen operator track available items, sell products, manage stock, and understand sales performance.

## 2. Signature Feature – RushReady Planner

The RushReady Planner checks whether the available stock will be sufficient during an expected busy period.

It calculates the expected stock requirement using the number of items sold and the expected rush percentage.

**Example:**

- Items sold: 20 Samosas
- Current stock: 25
- Rush percentage: 50%
- Required stock: 30
- Shortage: 5 Samosas

This helps the canteen operator plan additional stock before a busy period.

## 3. Features

- View available stock and item prices.
- Sell items and generate bills.
- Apply a 10% discount on bills of ₹200 or more.
- Restock canteen items.
- Search for items by name.
- Display low-stock and out-of-stock alerts.
- Generate daily sales reports.
- Rank items according to revenue.
- Maintain a bill book.
- Calculate future stock requirements using the RushReady Planner.

## 4. How to Run the Project

### Requirements

- Java 25
- Any Java-compatible editor or terminal.

### Steps

1. Download or clone this repository.
2. Open the project folder.
3. Open a terminal in the project folder.
4. Run the following command:

```bash
java Main.java
```

5. Follow the menu displayed on the screen.

## 5. Parallel Arrays Used

The project uses parallel arrays to store item information.

| Index | Item | Price | Initial Stock |
|---|---|---:|---:|
| 0 | Samosa | ₹15 | 40 |
| 1 | Tea | ₹10 | 60 |
| 2 | Sandwich | ₹40 | 15 |
| 3 | Juice | ₹30 | 20 |
| 4 | Noodles | ₹35 | 25 |
| 5 | Cold Coffee | ₹50 | 10 |

All arrays use the same index to represent the same item.

For example, index `0` represents Samosa in the item, price, stock, sold, and revenue arrays.

## 6. What I Discovered

1. **Using clone() for safe sorting:** I learned that creating copies of arrays using `clone()` allows me to perform revenue ranking without changing the original arrays. This keeps the original item order and stock information unchanged.

2. **RushReady Planner calculation:** I learned how to calculate future stock requirements using a rush percentage. For example, when 20 Samosas are sold, current stock is 25, and expected rush is 50%, the required stock becomes 30. Therefore, 5 more Samosas are needed.

3. **Parallel arrays:** I learned that the same index in different arrays represents the same item. When swapping item names during revenue ranking, I must also swap their corresponding revenue values.

## 7. Hardest Bug and How I Fixed It

One difficult problem was keeping item names and revenue values correctly matched during revenue ranking.

If I changed only the revenue array, the wrong revenue could appear beside an item.

I fixed this by swapping the corresponding item names and revenue values together.

This helped me understand how parallel arrays work and why their indexes must remain matched.

## 8. Current Limitations

- The program stores information in arrays, so data resets when the program closes.
- The bill book can store a maximum of 50 bills in one run.
- Entering letters where a number is expected is not fully handled and may cause an input error.
- The application currently works through a console menu.

## 9. Future Improvements

- Add better validation for non-numeric input.
- Save sales and stock information permanently.
- Add a graphical user interface.
- Generate downloadable sales reports.
- Increase bill storage capacity.

## 10. Technology Used

- Java 25
- Scanner
- Variables and data types
- Type conversion and parsing
- Operators
- Conditional statements
- Loops
- User-defined methods
- String methods
- One-dimensional arrays
- Array cloning
- Manual sorting using loops

## 11. Project Structure

```text
RushReady/
│
├── Main.java
├── README.md
├── debugging-lab.md
├── test-cases.md
├── sampleop.txt
├── .gitignore
│
└── screenshots/
    └── demo.png
```
