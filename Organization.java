import java.util.ArrayList;

public class Organization {

    private ArrayList<Record> records;

    public Organization() {
        records = new ArrayList<>();
    }

    public void addRecord(Record record) {
        records.add(record);
    }

    public void showRecords() {

        if(records.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        for(Record r : records) {

            System.out.println(
                "Sponsor: " + r.getSponsorName() +
                " | Amount: ₹" + r.getAmount() +
                " | Engagement: " + r.getEngagement()
            );
        }
    }

    public int totalFunds() {

        int total = 0;

        for(Record r : records) {
            total += r.getAmount();
        }

        return total;
    }

    public int totalEngagement() {

        int total = 0;

        for(Record r : records) {
            total += r.getEngagement();
        }

        return total;
    }

    public ArrayList<Record> getRecords() {
        return records;
    }

}
