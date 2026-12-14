CS 491

## JUnit: Factorial

Nine JUnit 4 tests for `Factorial.factorial(n)`, valid for n from 0 to 12, using equivalence partitioning and boundary values.

| Input | Expected output |
| --- | --- |
| -10 (C1) | IllegalArgumentException |
| 7 (C2) | 5040 |
| 58 (C3) | IllegalArgumentException |
| -1 | IllegalArgumentException |
| 0 | 1 |
| 1 | 1 |
| 11 | 39916800 |
| 12 | 479001600 |
| 13 | IllegalArgumentException |

### Run in VS Code

1. Install the Extension Pack for Java.
2. Open the `Junit` folder and then `junitdemo/FactorialTest.java`.
3. In the Testing view, choose Enable Java Tests > JUnit, then Run Tests.

### Results

![JUnit results: 9 of 9 tests passing](Junit/junit-results.png)
