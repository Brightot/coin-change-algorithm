# Research on the Greedy Coin Change Algorithm

## 1. Introduction

For this project, I chose the Coin Change problem and focused on the Greedy Algorithm.

The Coin Change problem is about finding a way to make a particular amount using different coin values. The aim is usually to make that amount using the smallest number of coins possible.

The Greedy Algorithm works by choosing the largest coin that does not go over the amount still remaining. It keeps doing this until the amount has been made or no more coins can be selected.

I chose this algorithm because it is easy to understand and gives me a good opportunity to explain how an algorithm makes decisions at each step. However, one important thing I learned during my research is that Greedy does not always give the best answer for every set of coin values.

## 2. How the Algorithm Works

The steps of the Greedy Coin Change Algorithm are:

1. Take the available coin denominations and the amount that needs to be made.
2. Arrange the coin denominations from smallest to largest.
3. Start with the largest coin.
4. If the coin is smaller than or equal to the remaining amount, select it.
5. Subtract the selected coin from the remaining amount.
6. Continue selecting coins until the amount becomes zero.
7. If the remaining amount cannot be made, the algorithm cannot provide an exact solution.

The main idea is to always select the largest coin possible at each step instead of checking every possible combination.

## 3. Worked Example

For my first example, I used these coin denominations:

`[1, 2, 5, 10, 20, 50]`

The amount to make is 87.

The algorithm selects:

| Step | Coin selected | Amount remaining |
|------|---------------|------------------|
| 1 | 50 | 37 |
| 2 | 20 | 17 |
| 3 | 10 | 7 |
| 4 | 5 | 2 |
| 5 | 2 | 0 |

The final result is:

`[50, 20, 10, 5, 2]`

The algorithm uses 5 coins to make 87.

## 4. Does Greedy Always Give the Best Result?

One of the main things I found during my research is that the Greedy Algorithm does not always produce the minimum number of coins.

For example, consider these denominations:

`[1, 3, 4]`

The amount to make is 6.

The Greedy Algorithm chooses:

- 4, leaving 2.
- 1, leaving 1.
- 1, leaving 0.

This gives `[4, 1, 1]`, which uses 3 coins.

However, a better solution is:

`[3, 3]`

This uses only 2 coins.

This example shows that choosing the largest coin at every step does not always lead to the best overall result.

A coin system where Greedy produces an optimal result for every possible amount is known as a canonical coin system. The denominations `[1, 3, 4]` are an example of a system where Greedy is not always optimal.

## 5. Advantages and Disadvantages

### Advantages

- It is simple to understand and implement.
- It makes decisions without checking every possible combination.
- It can be efficient when the coin system works well with the Greedy approach.
- It is useful when a quick solution is needed.

### Disadvantages

- It does not always find the minimum number of coins.
- Its result depends on the available coin denominations.
- It does not go back and change earlier decisions.
- It may fail to find an exact amount if the denominations cannot make that amount.

## 6. Time and Space Complexity

For my Java implementation, I used the following variables:

- `d` = number of different coin denominations.
- `A` = target amount.
- `c` = smallest coin denomination.

### Time Complexity

My implementation first copies and sorts the coin denominations. Sorting takes O(d log d) time.

It then checks the denominations and selects coins until the remaining amount becomes zero or no more coins can be selected.

The number of selected coins cannot be greater than A/c because c is the smallest denomination.

Therefore, the overall worst-case time complexity of my implementation is:

**O(d log d + A/c)**

This includes sorting the denominations and the work involved in selecting the coins.

### Space Complexity

The implementation creates a copy of the denominations and an array to store the selected coins.

The copied denominations require O(d) space, while the selected coin array can hold up to A/c coins.

Therefore, the total space used, including the returned result, is:

**O(d + A/c)**

## 7. Greedy Algorithm Compared with Dynamic Programming

Another approach to the Coin Change problem is Dynamic Programming.

The main difference is how both approaches make decisions.

Greedy selects the largest available coin at each step and does not go back to change its decision.

Dynamic Programming considers smaller amounts and uses their results to work towards the target amount. It can find the minimum number of coins for arbitrary positive denominations when an exact solution exists.

| Greedy Algorithm | Dynamic Programming |
|------------------|---------------------|
| Makes one decision at a time | Builds solutions using smaller subproblems |
| Usually simpler to implement | Requires more planning and storage |
| Can be faster for suitable coin systems | Standard solution takes O(dA) time |
| Does not always give the optimal result | Can guarantee the minimum number of coins |

I focused on Greedy for this project because I wanted to demonstrate how a simple decision-making strategy works and also show its limitations.

## 8. Where the Algorithm Can Be Used

The Coin Change problem is related to situations where an amount needs to be represented using available values.

Some examples include:

- Cashiers calculating change.
- Vending machines returning change.
- Payment systems working with fixed denominations.
- Computer science problems involving optimisation and decision-making.

The Greedy approach is most suitable when the coin system is known to produce optimal results, or when a quick solution is more important than guaranteeing the minimum number of coins.

## 9. Research Sources

I used the following academic and educational sources to understand the Coin Change problem and the Greedy approach.

1. Kozen, D. and Zaks, S. (1991). *Optimal Bounds for the Change-Making Problem*. DAIMI Report Series, 20(371).  
   https://doi.org/10.7146/dpb.v20i371.6603

2. Pearson, D. (2005). *A Polynomial-Time Algorithm for the Change-Making Problem*. Operations Research Letters, 33(3), 231–234.  
   https://doi.org/10.1016/j.orl.2004.06.001

3. Kleinberg, J. and Tardos, É. *Algorithm Design – Coin-Changing: Greedy Algorithm*. Princeton University teaching material.  
   https://www.cs.princeton.edu/~wayne/kleinberg-tardos/pearson/04GreedyAlgorithms-2x2.pdf

## 10. What I Learned

From researching this algorithm, I learned that an algorithm can be simple and still have limitations. The Greedy approach makes decisions based on what looks best at the current step, but that does not mean the final answer will always be the best one.

The example using `[1, 3, 4]` helped me understand this properly because the algorithm selected three coins when only two were needed.

I also learned why it is important to analyse both time and space complexity instead of only looking at whether the code works.