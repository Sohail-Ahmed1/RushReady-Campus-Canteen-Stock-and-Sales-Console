# RushReady – Debugging Lab

## Bug 1: Array Copy Problem

### Buggy Code
```java
int[] revenue = {150, 540, 90};

int[] copy = revenue;

copy[0] = 0;

IO.println(Arrays.toString(revenue));
```

### My Prediction
I predict the original revenue array will also change because both variables refer to the same array.

### Actual Output
```text
[0, 540, 90]
```

### Explanation
Assigning one array variable to another does not create a new array. Both variables refer to the same array.

### Corrected Code
```java
int[] copy = revenue.clone();
```

### What I Learned
I learned that `clone()` creates a separate copy of an array.

---

## Bug 2: Array Index Out of Bounds

### Buggy Code
```java
int[] stock = new int[6];

stock[6] = 1;
```

### My Prediction
I predict that the program will show an array index error because the last valid index is 5.

### Actual Error Message
```text
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException:
Index 6 out of bounds for length 6
```

### Explanation
An array of length 6 has indexes from 0 to 5. Index 6 does not exist.

### Corrected Code
```java
stock[5] = 1;
```

### What I Learned
I learned that array indexing starts from 0 and ends at length - 1.

---

## Bug 3: Parallel Array Mismatch

### Buggy Code
```java
String[] items = {"Samosa", "Tea"};
int[] revenue = {150, 200};

// Only revenue values are swapped.
int temp = revenue[0];
revenue[0] = revenue[1];
revenue[1] = temp;
```

### My Prediction
I predict that the revenue values will change positions, but the item names will remain unchanged.

### Actual Output
```text
Samosa - 200
Tea - 150
```

### Explanation
The revenue values are no longer matched with their original items.

### Corrected Code
```java
String tempItem = items[0];
items[0] = items[1];
items[1] = tempItem;

int tempRevenue = revenue[0];
revenue[0] = revenue[1];
revenue[1] = tempRevenue;
```

### What I Learned
I learned that corresponding values in parallel arrays must be swapped together.

---

## Bug 4: Incorrect Average Bill

### Buggy Code
```java
int[] bills = {100, 200, 0, 0};

int total = 300;

double average = (double) total / bills.length;

IO.println(average);
```

### My Prediction
I predict that the output will be 75.0 because the array length is 4, even though only two bills were recorded.

### Actual Output
```text
75.0
```

### Explanation
The program divides the total by the array capacity instead of the number of recorded bills.

### Corrected Code
```java
int billCount = 2;

double average = (double) total / billCount;

IO.println(average);
```

### Correct Output
```text
150.0
```

### What I Learned
I learned that the average should be calculated using the actual number of bills, not the total array capacity.
