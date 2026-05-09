import java.io.File;
import java.util.Scanner;

class SalesRepWithoutHashMap {

    public static void main(String[] args) {

        File file = new File("c:\\temp\\products.txt");

        String reps[] = {"E011", "E012", "E013", "E014"};

        double totalSales[] = {0, 0, 0, 0};

        try {

            Scanner readData = new Scanner(file);

            if (readData.hasNextLine()) {
                readData.nextLine();
            }

            while (readData.hasNextLine()) {

                String row = readData.nextLine();

                if (row.trim().isEmpty()) {
                    continue;
                }

                String info[] = row.split("\t");

                String repID = info[5];

                double price = Double.parseDouble(info[2]);
                double quantity = Double.parseDouble(info[3]);

                double saleAmount = price * quantity;

                for (int i = 0; i < reps.length; i++) {

                    if (reps[i].equals(repID)) {

                        totalSales[i] = totalSales[i] + saleAmount;
                    }
                }
            }

            readData.close();

        } catch (Exception e) {

            System.out.println("File Error : " + e.getMessage());
        }

        System.out.println("\n===== Sales Total By Rep ID =====");

        for (int i = 0; i < reps.length; i++) {

            System.out.println(reps[i] + " : " + totalSales[i]);
        }
    }
}