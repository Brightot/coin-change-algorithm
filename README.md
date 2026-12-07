# coin-change-algorithm
Java implementation and analysis of the Greedy Coin Change Algorithm.
# Greedy Coin Change Algorithm

## 1. About the Project

For this project, I am working on the Greedy Coin Change Algorithm using Java.

The idea behind this algorithm is to make a target amount using the coins available. It does this by choosing the biggest coin it can use first, then moving on to smaller coins until the amount is reached.

The main thing about the greedy approach is that it makes the best choice it can at each step. However, this does not always mean that it will find the best overall solution. I will demonstrate this with examples in this project.

## 2. How the Algorithm Works

This is how my implementation works:

1. First, it checks that the amount is not negative.
2. It checks that the coin denominations have been provided.
3. It makes sure that all the coin values are greater than zero.
4. It makes a copy of the coin array and sorts it.
5. It starts with the biggest coin.
6. If the coin can fit into the remaining amount, it selects that coin.
7. It keeps selecting the same coin until it can no longer fit.
8. It then moves to the next smaller coin.
9. When the process finishes, it returns the coins selected. If the exact amount cannot be made, it returns `null`.

## 3. Examples

### Example 1: When Greedy works well

Available coins: `1, 2, 5, 10, 20, 50`

Target amount: `87`

Coins selected: `50, 20, 10, 5, 2`

Total number of coins: **5**

For this example, the greedy algorithm finds an optimal solution because it uses the minimum number of coins needed to make 87.

### Example 2: When Greedy does not find the best solution

Available coins: `1, 3, 4`

Target amount: `6`

Coins selected by Greedy: `4, 1, 1`

Total number of coins: **3**

But if we use `3 + 3`, we only need 2 coins.

This shows that the greedy algorithm does not always give the minimum number of coins. It depends on the denominations being used.

## 4. Technologies Used

These are the technologies I am using for this project:

- Java
- IntelliJ IDEA
- Maven
- JUnit 5 for testing
- Git and GitHub for version control

## 5. Project Structure

```text
CoinChangeProject
│
├── src
│   ├── main
│   │   └── java
│   │       └── coinchange
│   │           └── CoinChange.java
│   │
│   └── test
│       └── java
│           └── coinchange
│               └── CoinChangeTest.java
│
├── pom.xml
└── README.md
```

## 6. How to Run the Project

### Requirements

- Java JDK 25
- IntelliJ IDEA
- Maven

### Running the program

1. Clone the repository:

```bash
git clone https://github.com/Brightot/coin-change-algorithm.git
```

2. Open the downloaded project in IntelliJ IDEA.
3. Wait for Maven to load the dependencies.
4. Open `CoinChange.java`.
5. Run the `main` method to see the examples.

### Running the tests

To check that the implementation is working correctly, open `CoinChangeTest.java` and run the test class.

You can also run the tests using Maven:

```bash
mvn test
```

## 7. Time and Space Complexity

For my implementation, I am using:

- `d` = number of coin denominations.
- `A` = target amount.
- `c` = smallest coin denomination.

### Time Complexity

First, the program sorts the coin denominations. Sorting takes **O(d log d)** time.

After sorting, the algorithm goes through the denominations from largest to smallest. It keeps selecting coins while they fit into the remaining amount.

The maximum number of coins that can be selected is based on the target amount divided by the smallest coin.

Therefore, the overall worst-case time complexity of my implementation is:

**O(d log d + A/c)**

This means that the time taken depends on both the number of denominations and the number of coins that may need to be selected.

### Space Complexity

The program creates a copy of the original denominations and another array to store the selected coins.

The space used is:

**O(d + A/c)**

The amount of memory needed for the selected coins depends on the target amount and the smallest denomination.

## 8. Advantages and Disadvantages

### Advantages

- It is quite simple to understand and implement.
- It makes decisions quickly without checking every possible combination.
- It can work well with coin systems where the greedy choices produce an optimal result.

### Disadvantages

- It does not always find the minimum number of coins.
- The result depends on the denominations available.
- It can sometimes miss a better combination because it chooses the biggest possible coin first.

## 9. Testing

I have added JUnit tests to check that my implementation works with different inputs.

The tests currently cover:

- Normal coin change.
- A situation where the greedy algorithm does not find the optimal solution.
- An amount of zero.
- An amount that cannot be made.
- A negative target amount.
- Empty coin denominations.
- A denomination of zero.
- A negative denomination.
- Checking that the original denomination array is not changed.

So far, **all 9 tests are passing**.