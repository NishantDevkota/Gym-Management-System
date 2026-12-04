public class RegularMember extends GymMember {

    public RegularMember(String id, String name, String location, String phone, String email,
                         String gender, String dob, String startDate) {
        super(id, name, location, phone, email, gender, dob, startDate);
    }

    public String getPlan() { return "Regular"; }
    public double getDiscount() { return 0.05; }
    public double getPrice() { return 1000; }
    public double getNetAmount() { return getPrice() * (1 - getDiscount()); }

    public String displayDetails() {
        return baseInfo() + String.format(" %-10s %-10s %-15s %-15s",
                isActive, "Paid", getDiscount() * 100 + "%", getNetAmount());
    }
}
