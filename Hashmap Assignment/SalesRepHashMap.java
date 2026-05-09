import java.io.File;
import java.util.Scanner;
import java.util.HashMap;

class SalesRepHashMap {

    public static void main(String[] args) {

        File file = new File("c:\\temp\\products.txt");

        HashMap<String, Double> repSales = new HashMap<>();

        try {

            Scanner inputFile = new Scanner(file);

            if (inputFile.hasNextLine()) {
                inputFile.nextLine();
            }

            while (inputFile.hasNextLine()) {

                String line = inputFile.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                String values[] = line.split("\t");

                String repID = values[5];

                double price = Double.parseDouble(values[2]);
                double quantity = Double.parseDouble(values[3]);

                double totalAmount = price * quantity;

                if (repSales.containsKey(repID)) {

                    double previousTotal = repSales.get(repID);

                    totalAmount = totalAmount + previousTotal;
                }

                repSales.put(repID, totalAmount);
            }

            inputFile.close();

        } catch (Exception e) {

            System.out.println("Error Reading File : " + e.getMessage());
        }

        System.out.println("\n===== Sales Report By Rep ID =====");

        for (String id : repSales.keySet()) {

            System.out.println(id + " --> " + repSales.get(id));
        }
    }
}