## RushReady – Campus Canteen Stock and Sales Console

 1. Problem Solved

RushReady is a Java 25 console-based application that helps manage a campus canteen's stock, sales, bills, and daily revenue.

 2. Signature Feature – RushReady Planner

The RushReady Planner checks whether the available stock will be enough during a busy period.

It calculates the expected stock requirement using the number of items sold and the rush percentage.

Example:

- Items sold: 20 Samosas
- Current stock: 25
- Rush percentage: 50%
- Required stock: 30
- Shortage: 5 Samosas

 3. Features

- View available stock and item prices.
- Sell items and generate bills.
- Apply a 10% discount on bills of ₹200 or more.
- Restock canteen items.
- Search for items by name.
- Display low-stock and out-of-stock alerts.
- Generate daily sales reports.
- Rank items according to revenue.
- Maintain a bill book.
- Calculate stock requirements using the RushReady Planner.

 4. How to Run the Project

Requirements:
- Java 25
- Any Java-compatible editor or terminal.

Steps:

1. Download or clone this repository.
2. Open the project folder.
3. Run the program using Java 25.

```bash
java Main.java
```

4. Follow the menu displayed on the screen.

 5. Parallel Arrays Used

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

 6. Two Things I Discovered

1. Array indexing starts from 0, not 1. This helped me understand how to access and update the correct item.
2. Parallel arrays must maintain matching indexes. If I sort revenue values, I must also move the corresponding item names.

 7. Hardest Bug and How I Fixed It

One difficult problem was keeping item names and revenue values correctly matched during revenue ranking.

If I changed only the revenue array, the wrong revenue could appear beside an item.

I fixed this by swapping the corresponding item names and revenue values together.

 8. Current Limitations

- The program stores information in arrays, so data resets when the program closes.
- The bill book can store a maximum of 50 bills in one run.
- Entering letters where a number is expected is not fully handled and may cause an input error.
- The application currently works through a console menu.

 9. Future Improvements

- Add better validation for non-numeric input.
- Save sales and stock information permanently.
- Add a graphical user interface.
- Generate downloadable sales reports.

 10. Technology Used

- Java 25
- Scanner
- Variables and data types
- Conditional statements
- Loops
- User-defined methods
- One-dimensional arrays
- String methods
