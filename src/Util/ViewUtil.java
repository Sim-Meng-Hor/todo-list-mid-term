package Util;

import Dao.ProductDaoImpl;
import model.Priority;
import model.Product;
import model.Status;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;
import service.ProductService;
import service.ProductServiceImpl;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import static java.lang.String.valueOf;

public class ViewUtil {

    public static void printMenu() {
        CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.setColumnWidth(0, 60, 120);
        table.addCell("===========| Welcome To ToDo List Management |===========", cellStyle);
        table.addCell("1)View All Task  2)Search All Task  3)Add new Task  4)Update Task", cellStyle);
        table.addCell("5)Delete Task  0)Exit", cellStyle);
        print(table.render(), true);
    }

    public static void print(String text, boolean isNewLine) {
        if (isNewLine)
            System.out.println(text);
        else
            System.out.print(text);
    }

    public static void printInfo(String text) {
            System.out.println(text);
    }

    public static void printHeader(String text) {
        Table table = new Table(1,
                BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell(text);
        print(table.render(), true);
    }

    public static void printProductList(List<Product> productList) {
        // 1. Create table with 11 columns and border style
        Table table = new Table(10, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        // 2. Add table header
        table.addCell("ID");
        table.addCell("TITLE");
        table.addCell("DESCRIPTION ");
        table.addCell("STATUS");
        table.addCell("PRIOROTY");
        table.addCell("DUE_DATE");
        table.addCell("CREATE_DATE");
//        table.addCell("UPDATE_DATE");
        table.addCell("IS_COMPLETED");
        table.addCell("CATEGORY");
        table.addCell("IS_DELETED");

        // 3. Add table data
        for (Product product : productList) {
            table.addCell(valueOf(product.getId()).toString());
            table.addCell(product.getTitle()!= null ? product.getTitle() : "");
            table.addCell(product.getDescription() != null ? product.getDescription() : "");
            table.addCell(product.getStatus().name());
            table.addCell(product.getPriority().name());
            table.addCell(product.getDueDate() != null ? product.getDueDate().toString() : "");
            table.addCell(product.getCreateDate() != null ? product.getCreateDate().toString() : "");
//            table.addCell(product.getUpdateDate() != null ? product.getUpdateDate().toString() : "");
            table.addCell(String.valueOf(product.getIsCompleted()));
            table.addCell(product.getCategory() != null ? product.getCategory() : "");
            table.addCell(String.valueOf(product.getDeleted()));
        }

        // 4. Render table
        print(table.render(), true);
    }


    public static  void viewAll(ProductService productService) {

        final int PAGE_SIZE = 5;

//        try {
            List<Product> products = productService.findAll();

            if (products == null || products.isEmpty()) {
                ViewUtil.printHeader("LIST OF TASK ");
                ViewUtil.printInfo("No Task found.");
                return;
            }

            int totalPages = (int) Math.ceil((double) products.size() / PAGE_SIZE);
            int currentPage = 0;

            while (true) {

                int start = currentPage * PAGE_SIZE;
                int end = Math.min(start + PAGE_SIZE, products.size());

                ViewUtil.printHeader(
                        "LIST OF TASK PAGE | Page " + (currentPage + 1) + "/" + totalPages +
                                " | Total: " + products.size()
                );

                Table table = new Table(10, BorderStyle.UNICODE_ROUND_BOX_WIDE);

                // Column widths
                table.setColumnWidth(0, 5, 6);     // ID
                table.setColumnWidth(1, 20, 30);   // Title
                table.setColumnWidth(2, 15, 20);   // Category
                table.setColumnWidth(3, 12, 15);   // Status
//                table.setColumnWidth(4, 12, 15);   // Priority
//                table.setColumnWidth(5, 12, 15);   // Due Date
//                table.setColumnWidth(6, 12, 15);   // Due Date
//                table.setColumnWidth(7, 12, 15);   // Due Date
//                table.setColumnWidth(8, 12, 15);   // Due Date
//                table.setColumnWidth(9, 12, 15);   // Due Date

                CellStyle header = new CellStyle(CellStyle.HorizontalAlign.center);
                CellStyle center = new CellStyle(CellStyle.HorizontalAlign.center);

                // Header
                table.addCell("ID", header);
                table.addCell("TITLE", header);
                table.addCell("DESCRIPTION", header);
                table.addCell("STATUS", header);
                table.addCell("PRIORITY", header);
                table.addCell("DUE DATE", header);
                table.addCell("CREATE_DATE", header);
                table.addCell("IS_COMPLETED", header);
                table.addCell("CATEGORY", header);
                table.addCell("DELETED", header);


                for (int i = start; i < end; i++) {
                    Product p = products.get(i);

                    table.addCell(String.valueOf(p.getId()), center);
                    table.addCell(p.getTitle());
                    table.addCell(p.getDescription());
                    table.addCell(p.getStatus() != null ? p.getStatus().name() : "N/A", center);
                    table.addCell(p.getPriority() != null ? p.getPriority().name() : "N/A", center);
                    table.addCell(p.getDueDate() != null ? p.getDueDate().toString() : "-", center);
                    table.addCell(p.getCreateDate().toString(), center);
                    table.addCell(String.valueOf(p.getIsCompleted()), center);
                    table.addCell(p.getCategory(), center);
                    table.addCell(String.valueOf(p.getDeleted()), center);
                }

                System.out.println(table.render());

                String choice = InputUtil.getText(
                        "Enter [N] Next | [P] Previous | [B] Back: "
                ).trim().toUpperCase();

                switch (choice) {
                    case "N" -> {
                        if (currentPage < totalPages - 1) currentPage++;
                        else TablePrinter.printWarning("Already at last page.");
                    }
                    case "P" -> {
                        if (currentPage > 0) currentPage--;
                        else TablePrinter.printWarning("Already at first page.");
                    }
                    case "B" -> {
                        return;
                    }
                    default -> TablePrinter.printError("Invalid option!");
                }
            }

//        } catch (RuntimeException e) {
//            ViewUtil.printHeader("ERROR");
//            TablePrinter.printError(e.getMessage());
//        }
    }

    public  static void SearchById(ProductService productService) {

        ViewUtil.printHeader("SEARCH Task");

        int id = InputUtil.readInt("Enter Task ID: ");
        Product product = productService.searchById(id);

        if (product == null) {
            TablePrinter.printError("Task not found!");
            return;
        }

        Table table = new Table(10, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        table.setColumnWidth(0, 5, 5);      // ID
        table.setColumnWidth(1, 15, 25);    // Title
        table.setColumnWidth(2, 20, 35);    // Description
        table.setColumnWidth(3, 12, 15);    // Status
        table.setColumnWidth(4, 12, 15);    // Priority
        table.setColumnWidth(5, 12, 15);    // Due Date
        table.setColumnWidth(6, 18, 20);    // Create Date
        table.setColumnWidth(7, 12, 15);    // Completed
        table.setColumnWidth(8, 15, 20);    // Category
        table.setColumnWidth(9, 10, 12);    // Deleted

        CellStyle header = new CellStyle(CellStyle.HorizontalAlign.center);
        CellStyle center = new CellStyle(CellStyle.HorizontalAlign.center);

        // Header
        table.addCell("ID", header);
        table.addCell("TITLE", header);
        table.addCell("DESCRIPTION", header);
        table.addCell("STATUS", header);
        table.addCell("PRIORITY", header);
        table.addCell("DUE DATE", header);
        table.addCell("CREATE DATE", header);
        table.addCell("DONE", header);
        table.addCell("CATEGORY", header);
        table.addCell("DELETED", header);

        // Data
        table.addCell(String.valueOf(product.getId()), center);
        table.addCell(product.getTitle());
        table.addCell(product.getDescription());
        table.addCell(
                product.getStatus() != null ? product.getStatus().name() : "N/A",
                center
        );
        table.addCell(
                product.getPriority() != null ? product.getPriority().name() : "N/A",
                center
        );
        table.addCell(
                product.getDueDate() != null ? product.getDueDate().toString() : "-",
                center
        );
        table.addCell(
                product.getCreateDate() != null ? product.getCreateDate().toString() : "-",
                center
        );
        table.addCell(String.valueOf(product.getIsCompleted()), center);
        table.addCell(product.getCategory(), center);
        table.addCell(String.valueOf(product.getDeleted()), center);

        System.out.println(table.render());
        InputUtil.pressEnterToContinue();
    }


    public static void addProduct(ProductService productService) {

        ViewUtil.printHeader("ADD NEW Task");

        // --- REQUIRED FIELDS ---
        String title = InputUtil.getText("Enter title: ");
        if (title.isBlank()) {
            TablePrinter.printError("Title cannot be empty!");
            return;
        }

        String description = InputUtil.getText("Enter description: ");
        if (description.isBlank()) {
            TablePrinter.printError("Description cannot be empty!");

            return;
        }

        // --- OPTIONAL DUE DATE ---
        LocalDate dueDate = InputUtil.getFutureDate("Enter due date [yyyy-MM-dd] : "); // getDate just returns LocalDate
        if (dueDate != null && dueDate.isBefore(LocalDate.now())) {
            TablePrinter.printError("Due date cannot be in the past!");
            return;
        }

        String categoryName = InputUtil.getText("Enter category name: ");
        if (categoryName.isBlank()) {
            TablePrinter.printError("Category cannot be empty!");
            return;
        }

        // --- DEFAULTS ---
        Status status = Status.valueOf("NOT_STARTED");      // Use a valid enum value from your project
        Priority priority = Priority.LOW;

        Product product = new Product();
        product.setTitle(title);
        product.setDescription(description);
        product.setDueDate(dueDate);  // can be null
        product.setStatus(status);
        product.setPriority(priority);
        product.setCategory(categoryName);
        product.setCompleted(false);

        boolean success = productService.save(product);
        if (success) {
            ViewUtil.printHeader("Added Successfully!");
        } else {
            TablePrinter.printError("Failed to add product!");
        }

        InputUtil.pressEnterToContinue();
    }




    public static void DeleteTaskById(ProductService productService){
        try {
            ViewUtil.printHeader("Delete Task By ID");

            Integer id = InputUtil.getInteger("Enter ID:");

            if (id == null || id <= 0) {
                ViewUtil.print("Invalid ID input", true);
                return;
            }

            String confirm = InputUtil.getText("Are you sure to delete? [Y/n]");

            if (!confirm.equalsIgnoreCase("y")) {
                ViewUtil.print("Delete cancelled", true);
                return;
            }

            // ✅ delete only AFTER confirmation
            boolean success = productService.DeleteById(id);

            if (success) {
                ViewUtil.print("✅Task deleted successfully", true);
            } else {
                ViewUtil.print("❎Delete failed: task not found", true);
            }

        } catch (Exception e) {
            ViewUtil.print("Input error. Please enter a valid number.", true);
        }
    }

    public static void updateProductById(ProductService productService) {

        ViewUtil.printHeader("UPDATE Task");

        try {
            int id = InputUtil.readInt("Enter Task ID: ");
            Product product = productService.searchById(id);

            if (product == null) {
                TablePrinter.printError("Product not found!");
                return;
            }

            ViewUtil.printInfo("Press ENTER to keep current value");

            // ---------- TITLE ----------
            String title = InputUtil.getOptionalText(
                    "Title (" + product.getTitle() + "): "
            );
            if (!title.isBlank()) {
                product.setTitle(title);
            }

            // ---------- DESCRIPTION ----------
            String description = InputUtil.getOptionalText(
                    "Description (" + product.getDescription() + "): "
            );
            if (!description.isBlank()) {
                product.setDescription(description);
            }

            // ---------- DUE DATE ----------
            try {
                LocalDate dueDate = InputUtil.getFutureDate(
                        "Due Date (" + product.getDueDate() + ") [yyyy-MM-dd]: "
                );
                if (dueDate != null) {
                    product.setDueDate(dueDate);
                }
            } catch (Exception e) {
                TablePrinter.printError("Invalid due date. Keeping old value.");
            }

            // ---------- STATUS ----------
            String statusInput = InputUtil.getOptionalText(
                    "Status (" + product.getStatus() + ") [NOT_STARTED | IN_PROGRESS | DONE]: "
            );
            if (!statusInput.isBlank()) {
                try {
                    product.setStatus(Status.valueOf(statusInput.toUpperCase()));
                } catch (IllegalArgumentException e) {
                    TablePrinter.printError("Invalid status. Keeping old value.");
                }
            }

            // ---------- PRIORITY ----------
            String priorityInput = InputUtil.getOptionalText(
                    "Priority (" + product.getPriority() + ") [LOW | MEDIUM | HIGH]: "
            );
            if (!priorityInput.isBlank()) {
                try {
                    product.setPriority(Priority.valueOf(priorityInput.toUpperCase()));
                } catch (IllegalArgumentException e) {
                    TablePrinter.printError("Invalid priority. Keeping old value.");
                }
            }

            // ---------- COMPLETED ----------
            String completedInput = InputUtil.getOptionalText(
                    "Completed (" + product.getIsCompleted() + ") [true/false]: "
            );
            if (!completedInput.isBlank()) {
                try {
                    product.setCompleted(Boolean.parseBoolean(completedInput));
                } catch (Exception e) {
                    TablePrinter.printError("Invalid completed value. Keeping old value.");
                }
            }

            // ---------- CATEGORY ----------
            String category = InputUtil.getOptionalText(
                    "Category (" + product.getCategory() + "): "
            );
            if (!category.isBlank()) {
                product.setCategory(category);
            }

            // ---------- UPDATE ----------
            boolean success = productService.update(product);
            if (success) {
                ViewUtil.printHeader("Updated Successfully!");
            }

        } catch (RuntimeException | SQLException e) {
            TablePrinter.printError(e.getMessage());
        }

        InputUtil.pressEnterToContinue();
    }


    public static void header(){
        System.out.println("""
                ████████╗ ██████╗ ██████╗  ██████╗     ██╗     ██╗███████╗████████╗
                ╚══██╔══╝██╔═══██╗██╔══██╗██╔═══██╗    ██║     ██║██╔════╝╚══██╔══╝
                   ██║   ██║   ██║██║  ██║██║   ██║    ██║     ██║███████╗   ██║  \s
                   ██║   ██║   ██║██║  ██║██║   ██║    ██║     ██║╚════██║   ██║  \s
                   ██║   ╚██████╔╝██████╔╝╚██████╔╝    ███████╗██║███████║   ██║  \s
                   ╚═╝    ╚═════╝ ╚═════╝  ╚═════╝     ╚══════╝╚═╝╚══════╝   ╚═╝  \s
                
                """);
    }






    public static void login(){
        CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        ViewUtil.printHeader("========| Welcome To Todo List Management |========");
        table.setColumnWidth(0, 50, 200);
        table.addCell("1 ) Login", cellStyle);
        table.addCell("0 ) Exit", cellStyle);
        print(table.render(), true);    }


}
