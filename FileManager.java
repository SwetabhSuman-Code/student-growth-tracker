import java.io.*;
import java.util.ArrayList;

public class FileManager {

    public static void saveRecords(ArrayList<Record> records) {

        try {

            FileWriter writer = new FileWriter("data.txt");

            for(Record r : records) {

                writer.write(r.toString());
                writer.write("\n");

            }

            writer.close();

            System.out.println("Data saved successfully.");

        } catch(Exception e) {

            System.out.println("Error saving data.");

        }

    }

    public static ArrayList<Record> loadRecords() {

        ArrayList<Record> records = new ArrayList<>();

        try {

            BufferedReader reader =
                new BufferedReader(new FileReader("data.txt"));

            String line;

            while((line = reader.readLine()) != null) {

                String parts[] = line.split(",");

                Record record =
                    new Record(
                        parts[0],
                        Integer.parseInt(parts[1]),
                        Integer.parseInt(parts[2])
                    );

                records.add(record);
            }

            reader.close();

        } catch(Exception e) {

            System.out.println("No previous data found.");

        }

        return records;
    }

}
