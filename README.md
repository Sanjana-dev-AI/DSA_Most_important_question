# DSA Most Important Questions

A collection of Java programs for practicing data structures and algorithms. Each folder focuses on a topic and contains small, standalone examples with hard-coded inputs.

This repository is intended for learning and revision rather than as a reusable library or production application.

## Topics Covered

| Folder | Topics and examples |
| --- | --- |
| `BitManupulation` | Even/odd checking with bit operations |
| `Question1_duplicate_item_find` | Finding duplicate elements |
| `Question2_Trapping_rain` | Trapping rain water |
| `Question3_slidingWindow` | Sliding-window problems |
| `Question4_LargestRectangle` | Largest rectangle in a histogram |
| `Question_5_NextGreaterEle` | Next greater element |
| `Question7` | Prime number checks and prime ranges |
| `Question8` | Binary/decimal conversion and Toeplitz matrices |
| `Question9_pattern` | Pattern printing |
| `Question10_Array` | Array reversal, subarrays, maximum subarray, and rainwater trapping |
| `Question11String` | String reversal, character frequency, vowel count, and related exercises |
| `Question12_Sortiing` | Bubble, insertion, selection, merge, and quick sort |
| `Question13_Recurrsion` | Factorial, grid paths, tiling, and N-Queens |
| `Question14_ArrayList` | ArrayList operations, nested lists, and container problems |
| `Question15_linkList` | Linked-list operations and prefix sums |
| `Question16Stack` | Stack operations and stack-based problems |
| `Question17_Tree` | Binary-tree construction and traversal |
| `Amazon_company_ques` | Interview-style array, list, sorting, and set problems |

## Repository Layout

- Most `.java` files are in the default package.
- Each standalone example generally has a `main` method.
- Some folders include compiled `.class` files alongside their source files.
- The repository does not currently contain a build tool, dependency manifest, or automated test suite.

## Requirements

- A Java Development Kit (JDK), version 8 or newer
- A terminal or command prompt

Check that Java is available:

```bash
java -version
javac -version
```

## Running an Example

The examples do not require external libraries. Compile a source file and run its public class from the repository root.

For example:

```bash
javac -d out Question10_Array/Array.java
java -cp out Array
```

Use the matching class name for another example:

```bash
javac -d out Question12_Sortiing/MergeSort.java
java -cp out MergeSort
```

Some source files depend on other classes in the same folder. Compile those files together when required:

```bash
javac -d out Question15_linkList/LinkedList.java
java -cp out LinkedList
```

The `out` directory is created by `javac` when it does not already exist.

## Notes

- Inputs are usually embedded directly in the source, so editing the file is the easiest way to try different values.
- File and folder names may contain spelling variations, such as `QueckSort`, `Recurssion`, and `Dublicate`.
- Some exercises are unfinished or contain experimental code. A source file may not compile until its incomplete section is corrected.
- The compiled `.class` files are included for convenience but are not needed to run the source examples.

## Contributing

Contributions are welcome. When adding a program:

1. Place it in the most relevant topic folder.
2. Keep it self-contained and use a clear public class name.
3. Add a `main` method for runnable examples.
4. Include a short comment or sample output when the problem is not obvious.
5. Compile the file before submitting it.
