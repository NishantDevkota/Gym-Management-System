public class PremiumMember extends GymMember {
    private String trainerName;
    private double dueAmount;

    public PremiumMember(String id, String name, String location, String phone, String email,
                         String gender, String dob, String startDate, String trainerName) {
        super(id, name, location, phone, email, gender, dob, startDate);
        this.trainerName = trainerName;
        this.dueAmount = 2000; // Starting due
    }

    public String getTrainerName() { return trainerName; }

    public String getPlan() { return "Premium"; }
    public double getDiscount() { return 0.15; }
    public double getPrice() { return 2000; }
    public double getNetAmount() { return dueAmount * (1 - getDiscount()); }

    public void payDue(double amount) {
        dueAmount = Math.max(0, dueAmount - amount);
    }

    public double getDueAmount() { return dueAmount; }

    public String displayDetails() {
        return baseInfo() + String.format(" %-10s %-10.2f %-15s %-15.2f",
                isActive, dueAmount, getDiscount() * 100 + "%", getNetAmount());
    }
}
