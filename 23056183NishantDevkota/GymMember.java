import java.io.Serializable;

public abstract class GymMember implements Serializable {
    protected String id, name, location, phone, email, gender, dob, startDate;
    protected boolean isActive;
    protected int attendanceCount;

    public GymMember(String id, String name, String location, String phone, String email,
                     String gender, String dob, String startDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.dob = dob;
        this.startDate = startDate;
        this.isActive = false;
        this.attendanceCount = 0;
    }

    public String getId() { return id; }

    public void activate() { isActive = true; }
    public void deactivate() { isActive = false; }
    public boolean isActive() { return isActive; }

    public void markAttendance() {
        if (isActive) attendanceCount++;
    }

    public int getAttendanceCount() { return attendanceCount; }

    public abstract String getPlan();
    public abstract double getDiscount();
    public abstract double getPrice();
    public abstract double getNetAmount();

    public String baseInfo() {
        return String.format("%-5s %-15s %-15s %-15s %-25s %-10s %-10s %-10s %-5s",
                id, name, location, phone, email, startDate, getPlan(), getPrice(), attendanceCount);
    }

    public abstract String displayDetails();
}
