import java.util.Scanner;
import java.util.Stack;

public class UndoRedoEditor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Stack<String> undoStack = new Stack<>();
        Stack<String> redoStack = new Stack<>();

        String text = "";  // current text

        System.out.println("Simple Text Editor (Undo / Redo)");
        System.out.println("Commands:");
        System.out.println("1. type <your text>");
        System.out.println("2. undo");
        System.out.println("3. redo");
        System.out.println("4. show");
        System.out.println("5. exit");

        while (true) {
            System.out.print("\nEnter command: ");
            String command = scanner.nextLine();

            if (command.startsWith("type")) {
                undoStack.push(text);     // save old state
                redoStack.clear();        // clear redo history

                String newText = command.substring(5);
                text += newText;          // append new text

                System.out.println("Text updated.");

            } else if (command.equals("undo")) {
                if (!undoStack.isEmpty()) {
                    redoStack.push(text);  // save current before undo
                    text = undoStack.pop();
                    System.out.println("Undo done.");
                } else {
                    System.out.println("Nothing to undo.");
                }

            } else if (command.equals("redo")) {
                if (!redoStack.isEmpty()) {
                    undoStack.push(text);  // save current before redo
                    text = redoStack.pop();
                    System.out.println("Redo done.");
                } else {
                    System.out.println("Nothing to redo.");
                }

            } else if (command.equals("show")) {
                System.out.println("Current Text: " + text);

            } else if (command.equals("exit")) {
                System.out.println("Exiting...");
                break;

            } else {
                System.out.println("Invalid command.");
            }
        }

        scanner.close();
    }
}
