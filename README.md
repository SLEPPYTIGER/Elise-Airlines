# Elise Airlines

Java (Swing) flight reservation / booking system project.

## Run (VS Code)

1. Open this folder in VS Code.
2. Install the **Extension Pack for Java** (if you don't already have it).
3. Open `src/MainFrame.java`.
4. Click **Run** above `public static void main(...)`.

## Project folders

- `src/` contains the `.java` source code.
- `out/` is compiled output (generated). It is ignored by git.

## Images

If you want to show pictures in the UI, put them in a folder like:

```
images/
  ticket.jpg
```

Then load them using a relative path in code (example for Swing):

```java
ImageIcon icon = new ImageIcon("images/ticket.jpg");
```

Avoid hard-coded paths like `C:/Users/...` because they won't work on other computers (or after pushing to GitHub).

