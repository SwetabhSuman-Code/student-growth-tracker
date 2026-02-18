public class Record {

    private String sponsorName;
    private int amount;
    private int engagement;

    public Record(String sponsorName, int amount, int engagement) {
        this.sponsorName = sponsorName;
        this.amount = amount;
        this.engagement = engagement;
    }

    public String getSponsorName() {
        return sponsorName;
    }

    public int getAmount() {
        return amount;
    }

    public int getEngagement() {
        return engagement;
    }

    public String toString() {
        return sponsorName + "," + amount + "," + engagement;
    }

}
