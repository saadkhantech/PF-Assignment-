import java.io.File;
import java.util.Scanner;
import java.util.HashMap;

class ProductSalesHashMap {

    public static void main(String[] args) {

        File file = new File("c:\\temp\\products.txt");

        HashMap<String, Double> productTotals = new HashMap<>();

        try {

            Scanner readFile = new Scanner(file);

            if (readFile.hasNextLine()) {
                readFile.nextLine();
            }

            while (readFile.hasNextLine()) {

                String record = readFile.nextLine();

                if (record.trim().isEmpty()) {
                    continue;
                }

                String data[] = record.split("\t");

                String productName = data[1];

                double price = Double.parseDouble(data[2]);
                double quantity = Double.parseDouble(data[3]);

                double total = price * quantity;

                if (productTotals.containsKey(productName)) {

                    double oldTotal = productTotals.get(productName);
                    total = total + oldTotal;
                }

                productTotals.put(productName, total);
            }

            readFile.close();

        } catch (Exception ex) {

            System.out.println("File Error : " + ex.getMessage());
        }

        System.out.println("\n===== Product Sales Summary =====");

        for (String key : productTotals.keySet()) {

            System.out.println(key + " --> " + productTotals.get(key));
        }
    }
}