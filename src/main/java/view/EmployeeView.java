
package view;

import dto.EmployeeCreateRequest;
import dto.EmployeeResponse;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class EmployeeView {

    private final Scanner scanner = new Scanner(System.in);

    // Create Employee
    public EmployeeCreateRequest createEmployee() {

        System.out.println(
                "======== [( Employee Creation )] ========="
        );

        String firstName =
                getStringInput(
                        scanner,
                        "[+] Input First Name: "
                );

        String lastName =
                getStringInput(
                        scanner,
                        "[+] Input Last Name: "
                );

        Double salary =
                getDoubleInput(
                        scanner,
                        "[+] Input Salary: "
                );

        LocalDate hireDate =
                getDateTimeInput(
                        scanner,
                        "[+] Input Hire Date (yyyy-MM-dd): "
                );

        return new EmployeeCreateRequest(
                firstName,
                lastName,
                salary,
                hireDate
        );
    }

    // Input ID
    public Long inputId() {

        while (true) {

            System.out.print("[+] Input ID: ");

            try {

                return Long.parseLong(
                        scanner.nextLine()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid ID format. Please input number."
                );
            }
        }
    }

    // String Validation
    private String getStringInput(
            Scanner sc,
            String context
    ) {

        while (true) {

            System.out.print(context);

            String input = sc.nextLine();

            if (
                    input.isBlank()
                            || !input.matches("[A-Za-z]{2,}")
            ) {

                System.out.println(
                        "Invalid Input. Try again."
                );

            } else {

                return input;
            }
        }
    }

    // Double Validation
    private Double getDoubleInput(
            Scanner sc,
            String context
    ) {

        while (true) {

            System.out.print(context);

            try {

                double salary =
                        Double.parseDouble(
                                sc.nextLine()
                        );

                if (salary < 0) {

                    System.out.println(
                            "Salary can't be negative."
                    );

                    continue;
                }

                return salary;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid Double value. Try again."
                );
            }
        }
    }

    // Date Validation
    private LocalDate getDateTimeInput(
            Scanner sc,
            String context
    ) {

        while (true) {

            System.out.print(context);

            String input = sc.nextLine();

            if (
                    !input.matches(
                            "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])$"
                    )
            ) {

                System.out.println(
                        "Invalid Format for Date (yyyy-MM-dd). Try Again."
                );

            } else {

                LocalDate result =
                        LocalDate.parse(input);

                if (
                        result.isAfter(LocalDate.now())
                ) {

                    System.out.println(
                            "Cannot hire employee from the future."
                    );

                } else {

                    return result;
                }
            }
        }
    }

    // Display Single Employee
    public void displayEmployeeResponse(
            EmployeeResponse response,
            String context
    ) {

        Table table = new Table(
                3,
                BorderStyle.CLASSIC
        );

        table.addCell(context, 3);

        table.addCell("ID");
        table.addCell(
                response.id().toString(),
                2
        );

        table.addCell("First Name");
        table.addCell(
                response.firstName(),
                2
        );

        table.addCell("Last Name");
        table.addCell(
                response.lastName(),
                2
        );

        table.addCell("Salary");
        table.addCell(
                response.salary().toString(),
                2
        );

        table.addCell("Hire Date");
        table.addCell(
                response.hireDate().toString(),
                2
        );

        System.out.println(table.render());
    }

    // Display Employee List
    public void displayTableEmployee(
            List<EmployeeResponse> responses
    ) {

        Table table = new Table(
                5,
                BorderStyle.CLASSIC
        );

        String[] columns = {
                "ID",
                "First Name",
                "Last Name",
                "Salary",
                "Hire Date"
        };

        for (String column : columns) {

            table.addCell(column);
        }

        responses.forEach(
                employee -> {

                    table.addCell(
                            employee.id().toString()
                    );

                    table.addCell(
                            employee.firstName()
                    );

                    table.addCell(
                            employee.lastName()
                    );

                    table.addCell(
                            employee.salary().toString()
                    );

                    table.addCell(
                            employee.hireDate().toString()
                    );
                }
        );

        System.out.println(table.render());
    }

    // Menu
    public int showMenuAndGetOption() {

        System.out.println("""
                ============= [[++] Employee Management [++]] ============
                1. Create Employee
                2. Update Employee
                3. Get All Employee
                4. Get Employee By ID
                5. Delete Employee
                0. Exit
                """);

        while (true) {

            try {

                System.out.print(
                        "[-] Choose an option (0-5): "
                );

                int option = Integer.parseInt(
                        scanner.nextLine()
                );

                if (option < 0 || option > 5) {

                    System.out.println(
                            "Option must be between 0 and 5."
                    );

                    continue;
                }

                return option;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid menu option. Try again."
                );
            }
        }
    }
}










//package view;
//
//import dto.EmployeeCreateRequest;
//import dto.EmployeeResponse;
//import model.Employee;
//import org.nocrala.tools.texttablefmt.BorderStyle;
//import org.nocrala.tools.texttablefmt.Table;
//
//import java.time.LocalDate;
//import java.util.List;
//import java.util.Scanner;
//
//public class EmployeeView {
//    private final Scanner scanner = new Scanner(System.in);
//
//    public EmployeeCreateRequest creareEmployee() {
//        System.out.println("======== [( Employee Creation )] =========");
//        String firstName = getStringInput(scanner, "[+] Input First Name: ");
//
//        String lastName = getStringInput(scanner, "[+] Input Last Name: ");
//
//        Double salary = getDoubleInput(scanner, "[+] Input Salary: ");
//
//        LocalDate hireDate = getDateTimeInput(scanner, "[+] Input Hire Date(yyyy-MM-dd: ");
//
//        return new EmployeeCreateRequest(
//                firstName, lastName, salary, hireDate
//        );
//    }
//
//    public Long inputId() {
//        while (true) {
//            System.out.print("[+] Input ID: ");
//            try {
//                return Long.parseLong(scanner.nextLine());
//            } catch (NumberFormatException e) {
//                System.out.println("Invalid ID format. Please input number");
//            }
//        }
//    }
//
//    private String getStringInput(Scanner sc, String context) {
//        while (true) {
//            System.out.print(context);
//            String input = sc.nextLine();
//            if (input.isBlank() || !input.matches("[A-Za-z]{2,}")) {
//                System.out.println("Invalid Input. try again.");
//            } else {
//                return input;
//            }
//        }
//    }
//
//    private Double getDoubleInput(Scanner sc, String context) {
//        while (true) {
//            System.out.print(context);
//            try {
//                double salary = Double.parseDouble(sc.nextLine());
//                if (salary < 0) {
//                    System.out.println("Salary can't be negative");
//                    continue;
//                }
//            } catch (NumberFormatException e) {
//                System.out.println("Invalid Double value. Try again.");
//            }
//        }
//    }
//
//    private LocalDate getDateTimeInput(Scanner sc, String context){
//        while(true){
//            System.out.println(context);
//            String input=sc.nextLine();
//
//            if (!input.matches("^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])$")) {
//                System.out.println("Invalid Format for Date (yyyy-MM-dd). Try Again.");
//            } else {
//                LocalDate result = LocalDate.parse(input);
//                if (result.isAfter(LocalDate.now())) {
//                    System.out.println("Cannot hire employee from the future");
//                } else {
//                    return result;
//                }
//            }
//        }
//    }
//
//    public void displayEmployeeRespone(EmployeeResponse response, String contex){
//        Table table=new Table(
//                3,
//                BorderStyle.CLASSIC
//        );
//        table.addCell(contex,3);
//        table.addCell("ID");
//        table.addCell(response.id().toString(), 2);
//
//        table.addCell("Fist Name");
//        table.addCell(response.firstName(), 2);
//
//        table.addCell("Last Name");
//        table.addCell(response.lastName(), 2);
//
//        table.addCell("Salary");
//        table.addCell(response.salary().toString(), 2);
//
//        table.addCell("Hire Date");
//        table.addCell(response.hireDate().toString(), 2);
//        System.out.println(table.render());
//    }
//
//    public void displayTableEmployee(List<EmployeeResponse>responses){
//        Table table=new Table(
//                5,
//                BorderStyle.CLASSIC
//        );
//
//        String[] columns={
//                "ID", "First Name", "Last Name", "Salary", "Hire Date"
//        };
//        for(String column:columns){
//            table.addCell(column);
//        }
//
//        responses.forEach(
//                user->{
//                    table.addCell(user.id().toString());
//                    table.addCell(user.firstName());
//                    table.addCell(user.lastName());
//                    table.addCell(user.salary().toString());
//                    table.addCell(user.hireDate().toString());
//                }
//        );
//        System.out.println(table.render());
//    }
//
//    public int showMenuAndGetOption(){
//        System.out.println("""
//                ============= [[++] Employee Management [++]] ============
//                1. Create Employee
//                2. Update Employee
//                3. Get All Employee
//                4. Get Employee By ID
//                5. Delete Employee
//                0. Exit
//                """);
//        System.out.print("[-] Choose an option(1-5): ");
//        return Integer.parseInt(scanner.nextLine());
//    }
//
//}