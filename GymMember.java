package BLUEJ;

public abstract class GymMember {
private String id, name, location, phone, email, gender, dob, membershipStartDate;
private boolean isActive;
private int attendanceCount;

public GymMember(String id, String name, String location, String phone, String email, String gender, String dob, String membershipStartDate) {
    this.id = id;
    this.name = name;
    this.location = location;
    this.phone = phone;
    this.email = email;
    this.gender = gender;
    this.dob = dob;
    this.membershipStartDate = membershipStartDate;
    this.isActive = false;
    this.attendanceCount = 0;
}

public void activate() {
    isActive = true;
}

public void deactivate() {
    isActive = false;
}

public void markAttendance() {
    if (isActive) {
        attendanceCount++;
    }
}

public String getId() { return id; }
public String getName() { return name; }
public String getLocation() { return location; }
public String getPhone() { return phone; }
public String getEmail() { return email; }
public String getGender() { return gender; }
public String getDob() { return dob; }
public String getMembershipStartDate() { return membershipStartDate; }
public boolean isActive() { return isActive; }
public int getAttendanceCount() { return attendanceCount; }

public abstract double getPaidAmount();

@Override
public String toString() {
    return String.format(
        "ID: %s\nName: %s\nLocation: %s\nPhone: %s\nEmail: %s\nGender: %s\nDOB: %s\nMembership Start Date: %s\nActive: %b\nAttendance: %d",
        id, name, location, phone, email, gender, dob, membershipStartDate, isActive, attendanceCount
    );
}
}
