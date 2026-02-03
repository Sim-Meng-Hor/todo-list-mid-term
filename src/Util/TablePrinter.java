package Util;

import java.util.ArrayList;
import java.util.List;

public final class TablePrinter {

    private final List<String> headers;
    private final List<List<String>> rows;
    private final List<Integer> columnWidths;

    public TablePrinter(String... headers) {
        this.headers = new ArrayList<>();
        this.rows = new ArrayList<>();
        this.columnWidths = new ArrayList<>();

        for (String header : headers) {
            String h = header != null ? header : "";
            this.headers.add(h);
            this.columnWidths.add(h.length());
        }
    }



    public void clear() {
        rows.clear();
    }

    public void print() {
        printSeparator();
        printRow(headers);
        printSeparator();

        if (rows.isEmpty()) {
            printEmpty("|");
        } else {
            rows.forEach(this::printRow);
        }

        printSeparator();
    }

    private void printSeparator() {
        System.out.print("+");
        for (int w : columnWidths) {
            System.out.print("-".repeat(w + 2) + "+");
        }
        System.out.println();
    }


    private void printRow(List<String> row) {
        System.out.print("|");
        for (int i = 0; i < row.size(); i++) {
            System.out.printf(" %-" + columnWidths.get(i) + "s |", row.get(i));
        }
        System.out.println();
    }

    private void printEmpty(String border) {
        System.out.println(border + " No data available".formatted()
                + " ".repeat(getTotalWidth() - 18) + border);
    }

    private int getTotalWidth() {
        int total = 1;
        for (int w : columnWidths) {
            total += w + 3;
        }
        return total;
    }

    public static void printSuccess(String msg) {
        System.out.println("✅ " + msg);
    }

    public static void printError(String msg) {
        System.out.println("❌ " + msg);
    }

    public static void printWarning(String msg) {
        System.out.println("⚠️  " + msg);
    }

    public static void printInfo(String msg) {
        System.out.println("ℹ️  " + msg);
    }
}
