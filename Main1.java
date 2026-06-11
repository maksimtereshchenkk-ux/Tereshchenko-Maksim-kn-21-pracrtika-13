import java.io.*;
import java.util.Scanner;

class FileAppException extends Exception { public FileAppException(String m) { super(m); } }

public class Main1 {
    private static final String FILE_NAME = "data.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("\n1. Записати (кілька рядків)\n2. Читати все\n3. Читати діапазон\n4. Вставити у рядок\n5. Вихід");
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 -> writeLines(sc);
                    case 2 -> readAll();
                    case 3 -> readRange(sc);
                    case 4 -> insertAtLine(sc);
                    case 5 -> { return; }
                }
            } catch (Exception e) { System.out.println("Помилка: " + e.getMessage()); }
        }
    }

    public static void writeLines(Scanner sc) throws IOException {
        System.out.println("Введіть текст (введіть 'end' для завершення):");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            while (true) {
                String line = sc.nextLine();
                if (line.equalsIgnoreCase("end")) break;
                bw.write(line);
                bw.newLine();
            }
        }
    }

    public static void readAll() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line; int i = 1;
            while ((line = br.readLine()) != null) {
                System.out.println(i++ + ". " + line);
            }
        }
    }

    public static void readRange(Scanner sc) throws IOException {
        System.out.print("Початковий рядок: "); int start = Integer.parseInt(sc.nextLine());
        System.out.print("Кінцевий рядок: "); int end = Integer.parseInt(sc.nextLine());
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line; int i = 1;
            while ((line = br.readLine()) != null) {
                if (i >= start && i <= end) System.out.println(i + ". " + line);
                i++;
            }
        }
    }

    public static void insertAtLine(Scanner sc) throws IOException {
        String[] lines = new String[100];
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) lines[count++] = line;
        }

        System.out.print("Введіть номер рядка для вставки: ");
        int pos = Integer.parseInt(sc.nextLine()) - 1;
        System.out.print("Введіть новий текст: ");
        String newText = sc.nextLine();

        for (int i = count; i > pos; i--) lines[i] = lines[i - 1];
        lines[pos] = newText;
        count++;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < count; i++) {
                bw.write(lines[i]);
                bw.newLine();
            }
        }
    }
}