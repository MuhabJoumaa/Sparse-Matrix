package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static SparseMatrix readMatrixFromFile(final Scanner scanner) {
        SparseMatrix matrix = null;
        while (matrix == null) {
            System.out.print("Enter the full path with the filename: ");
            String fileName = scanner.next();
            try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
                String line = br.readLine();
                if (line != null) {
                    String[] dimensions = line.trim().split(" ");
                    int m = Integer.parseInt(dimensions[0]), n = Integer.parseInt(dimensions[1]);
                    matrix = new SparseMatrix(m, n);
                    while ((line = br.readLine()) != null) {
                        String[] elements = line.trim().split(" ");
                        int row = Integer.parseInt(elements[0]), col = Integer.parseInt(elements[1]),
                                value = Integer.parseInt(elements[2]);
                        matrix.add(row, col, value);
                    }
                }
            } catch (IOException ex) {
                System.out.println("Error reading the file: " + ex.getMessage() + ".");
                matrix = null;
            } catch (NumberFormatException ex) {
                System.out.println("Invalid format in the file.\nPlease check the content.");
                matrix = null;
            }
        }
        return matrix;
    }

    static SparseMatrix readMatrixFromConsole(final Scanner scanner) {
        int m, n, nonZeroElements;
        while (true) {
            try {
                System.out.println("Enter the number of the rows (positive integer):");
                m = Integer.parseInt(scanner.next());
                if (m <= 0) throw new NumberFormatException();
                break;
            } catch (NumberFormatException | InputMismatchException ex) {
                System.out.println("Invalid input.\nPlease enter a positive integer for the rows.");
            }
        }
        while (true) {
            try {
                System.out.println("Enter the number of the columns (positive integer):");
                n = Integer.parseInt(scanner.next());
                if (n <= 0) throw new NumberFormatException();
                break;
            } catch (NumberFormatException | InputMismatchException ex) {
                System.out.println("Invalid input.\nPlease enter a positive integer for the columns.");
            }
        }
        SparseMatrix matrix = new SparseMatrix(m, n);
        while (true) {
            try {
                System.out.println("Enter the number of the non-zero elements:");
                nonZeroElements = Integer.parseInt(scanner.next());
                if (nonZeroElements < 0) throw new NumberFormatException();
                break;
            } catch (NumberFormatException | InputMismatchException ex) {
                System.out.println("Invalid input.\nPlease enter a non-negative integer for the non-zero elements.");
            }
        }
        for (int i = 0; i < nonZeroElements; i++) {
            int row, col, value;
            while (true) {
                try {
                    System.out.println("Enter the row index (0 to " + (m - 1) + ") for the non-zero element " + (i + 1) + ":");
                    row = Integer.parseInt(scanner.next());
                    if (row < 0 || row >= m) throw new NumberFormatException();
                    break;
                } catch (NumberFormatException | InputMismatchException ex) {
                    System.out.println("Invalid input.\nPlease enter a valid row index.");
                }
            }
            while (true) {
                try {
                    System.out.println("Enter the column index (0 to " + (n - 1) + ") for the non-zero element " + (i + 1) + ":");
                    col = Integer.parseInt(scanner.next());
                    if (col < 0 || col >= n) throw new NumberFormatException();
                    break;
                } catch (NumberFormatException | InputMismatchException ex) {
                    System.out.println("Invalid input.\nPlease enter a valid column index.");
                }
            }
            while (true) {
                try {
                    System.out.println("Enter the value for the non-zero element at (" + row + ", " + col + "):");
                    value = Integer.parseInt(scanner.next());
                    break;
                } catch (NumberFormatException | InputMismatchException ex) {
                    System.out.println("Invalid input.\nPlease enter a valid integer value.");
                }
            }
            matrix.add(row, col, value);
        }
        return matrix;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            SparseMatrix matrix;
            while (true) {
                System.out.println("1. Read the matrix from console");
                System.out.println("2. Read the matrix from file");
                System.out.println("3. Exit");
                System.out.print("Choose an option: ");
                int choice;
                while (true) {
                    try {
                        choice = Integer.parseInt(scanner.next());
                        if (choice < 1 || choice > 3) throw new NumberFormatException();
                        break;
                    } catch (NumberFormatException ex) {
                        System.out.println("Invalid option.\nPlease enter 1, 2, or 3.");
                    }
                }
                if (choice == 1) {
                    matrix = readMatrixFromConsole(scanner);
                } else if (choice == 2) {
                    matrix = readMatrixFromFile(scanner);
                } else {
                    System.out.println("Exiting...");
                    break;
                }
                if (matrix != null) {
                    int b;
                    while (true) {
                        try {
                            System.out.print("Enter the value of b: ");
                            b = Integer.parseInt(scanner.next());
                            break;
                        } catch (NumberFormatException | InputMismatchException ex) {
                            System.out.println("Invalid input.\nPlease enter a valid integer number.");
                        }
                    }
                    System.out.println("\nThe original Matrix:");
                    matrix.printMatrix();
                    matrix.rearrange(b);
                    System.out.println("\nThe rearranged Matrix:");
                    matrix.printMatrix();
                }
            }
        }
    }
}
