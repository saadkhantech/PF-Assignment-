import java.io.File;
import java.util.Scanner;

class ProductSalesWithoutHashMap {

    public static void main(String[] args) {

        File file = new File("c:\\temp\\products.txt");

        String products[] = {"Product A", "Product B", "Product C", "Product D"};

        double salesTotals[] = {0, 0, 0, 0};

        try {

            Scanner input = new Scanner(file);

            if (input.hasNextLine()) {
                input.nextLine();
            }

            while (input.hasNextLine()) {

                String line = input.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                String data[] = line.split("\t");

                String productName = data[1];

                double price = Double.parseDouble(data[2]);
                double quantity = Double.parseDouble(data[3]);

                double amount = price * quantity;

                for (int i = 0; i < products.length; i++) {

                    if (products[i].equals(productName)) {

                        salesTotals[i] = salesTotals[i] + amount;
                    }
                }
            }

            input.close();

        } catch (Exception e) {

            System.out.println("Problem Reading File: " + e.getMessage());
        }

        System.out.println("\n===== Product Sales Report =====");

        for (int i = 0; i < products.length; i++) {

            System.out.println(products[i] + " : " + salesTotals[i]);
        }
    }
}