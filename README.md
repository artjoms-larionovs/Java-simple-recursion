# Java-simple-recursion
A program that implements Newton's algorithm for finding square roots
Since loop operators were not used as required, recursion must be used.
The Math.sqrt method was not used. Newton's algorithm is used.
The idea behind Newton's algorithm:
1) Enter a number x
2) Set the variable guess to x / 2
3) As long as the `guess` variable has not reached the specified precision
(for example, 3 decimal places, or |guess – x/guess| > 0.0001), repeat:
- Set the `guess` variable to the average of `guess` and `x/guess`
