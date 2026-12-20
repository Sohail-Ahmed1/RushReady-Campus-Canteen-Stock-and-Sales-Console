# RushReady -- Test Cases

## 1. Purpose

The purpose of testing is to check whether the major features of
RushReady work correctly and produce the expected results.

## 2. Test Cases

  -----------------------------------------------------------------------
  Test No.          Test Scenario     Input             Expected Result
  ----------------- ----------------- ----------------- -----------------
  1                 Sell Samosa       Quantity: 10      Bill ₹150,
                                                        remaining stock
                                                        30

  2                 Sell Sandwich     Quantity: 5       Original bill
                    with discount                       ₹200, 10%
                                                        discount, final
                                                        bill ₹180

  3                 Sell Tea without  Quantity: 19      Bill ₹190, no
                    discount                            discount

  4                 Enter invalid     Quantity: 0       Reject quantity
                    quantity                            and ask again

  5                 Sell more than    Samosa quantity:  Reject sale;
                    available stock   41                stock remains 40

  6                 Enter invalid     Item number: 7    Reject invalid
                    item number                         item number

  7                 Search item       `TEA`             Tea is found

  8                 Search            Pizza             Display item not
                    unavailable item                    found

  9                 Sell all Cold     Sell 10, then try First sale
                    Coffee            1 more            succeeds; second
                                                        attempt reports
                                                        out of stock

  10                Sales report      Make no sales     Display
                    without sales                       `No sales yet.`
  -----------------------------------------------------------------------

## 3. RushReady Planner Tests

  -----------------------------------------------------------------------
  Test No.          Test Scenario     Input             Expected Result
  ----------------- ----------------- ----------------- -----------------
  11                Check stock       Sold: 20, stock:  Required: 30,
                    shortage          25, rush: 50%     shortage: 5

  12                Check sufficient  Sold: 10, stock:  Required: 15,
                    stock             30, rush: 50%     stock is
                                                        sufficient
  -----------------------------------------------------------------------

**Note for Test 11:** To reproduce this example through the normal
program, first restock Samosa by 5 units, then sell 20. This leaves 25
units in stock.

## 4. Testing Status


-   [ ] Test 1 -- Samosa sale
-   [ ] Test 2 -- Sandwich discount
-   [ ] Test 3 -- Tea sale
-   [ ] Test 4 -- Invalid quantity
-   [ ] Test 5 -- Insufficient stock
-   [ ] Test 6 -- Invalid item number
-   [ ] Test 7 -- Search Tea
-   [ ] Test 8 -- Search Pizza
-   [ ] Test 9 -- Out-of-stock handling
-   [ ] Test 10 -- Empty sales report
-   [ ] Test 11 -- RushReady shortage
-   [ ] Test 12 -- RushReady sufficient stock
