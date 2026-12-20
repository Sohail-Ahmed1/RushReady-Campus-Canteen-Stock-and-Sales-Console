# RushReady – Debugging Lab

## Example 1: Array Copy Bug

**Problem:**

```java
int[] revenue = {150, 540, 90};

int[] copy = revenue;
copy[0] = 0;

IO.println(Arrays.toString(revenue));
```

**Output:**

```text
[0, 540, 90]
```

**Why did this happen?**

Both `revenue` and `copy` refer to the same array. So changing one also changes the other.

**Solution:**

```java
int[] copy = revenue.clone();
```

Now `copy` is a separate array, and changing it will not change the original array.

---

## Example 2: Array Index Bug

**Problem:**

```java
int[] stock = new int[6];

stock[6] = 1;
```

**Error:**

```text
ArrayIndexOutOfBoundsException
```

**Why did this happen?**

An array of size 6 has indexes from 0 to 5. Index 6 does not exist.

**Solution:**

```java
stock[5] = 1;
```

We should always remember that array indexing starts from 0.

---

## Example 3: Parallel Array Mismatch

**Problem:**

Suppose we have two arrays:

```java
String[] items = {"Samosa", "Tea", "Sandwich"};

int[] revenue = {150, 540, 90};
```

If we change the revenue positions but do not change the item names, the wrong revenue may be shown for an item.

**Why did this happen?**

Both arrays use the same index to represent one item. Their positions must remain connected.

**Solution:**

When swapping revenue values, also swap the corresponding item names.

```java
int tempRevenue = revenue[0];
revenue[0] = revenue[1];
revenue[1] = tempRevenue;

String tempName = items[0];
items[0] = items[1];
items[1] = tempName;
```

Now the item names and revenue values stay matched.

---

## Example 4: Bill Average Bug

**Problem:**

```java
int[] bills = {100, 200, 0, 0};

int total = 300;

double average = (double) total / bills.length;

IO.println(average);
```

**Wrong Output:**

```text
75.0
```

**Why did this happen?**

The array size is 4, but only 2 bills were received. Dividing by the full array size gives the wrong average.

**Solution:**

```java
int billCount = 2;

double average = (double) total / billCount;

IO.println(average);
```

**Correct Output:**

```text
150.0
```

We should divide by the actual number of bills, not the total capacity of the array.

---

## What I Learned

1. Array indexing starts from 0.
2. The `clone()` method creates a separate copy of an array.
3. Parallel arrays must maintain matching indexes.
4. For calculating an average, we should use the actual number of records.
5. Debugging helps us understand and fix programming mistakes.