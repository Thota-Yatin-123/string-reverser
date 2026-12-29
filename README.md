# String Reverser

A simple Java console program that reverses a string entered by the user.

## How It Works

1. Enter a line of text.
2. The program reads each character from left to right.
3. Each character is added to the beginning of a new string, producing the reversed result.

## Requirements

- Java Development Kit (JDK)

## Compile and Run

```bash
git clone https://github.com/Thota-Yatin-123/string-reverser.git
cd string-reverser
javac StringReverser.java
java StringReverser
```

## Concepts Practised

- Reading a full line with `Scanner.nextLine()`
- String indexing with `charAt()`
- `String.length()` and `while` loops
- String concatenation

## Implementation Note

The program builds the reversed string through repeated concatenation. This keeps the implementation straightforward for a small exercise, though a `StringBuilder` would be more efficient for much longer inputs.

## Author

**Yatin Thota**
