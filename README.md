EASTER_EGG_URLS

# HTML Analyzer

A Java command-line tool that finds the deepest text in an HTML document and detects malformed HTML structures.

## Compilation
```bash
javac HtmlAnalyzer.java
```

## Usage
```bash
java HtmlAnalyzer <url>
```

## Output

The program outputs one of the following:
- The text found at the deepest level of the HTML structure
- `malformed HTML` if the HTML structure is invalid
- `URL connection error` if the URL cannot be accessed

## Requirements

- JDK 17 or higher