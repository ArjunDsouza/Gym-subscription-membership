package BLUEJ;

public class PremiumMember extends GymMember {
private String trainerName;
private double paidAmount;
private String removalReason;

private double dueAmount;

public double getDueAmount() {
    return dueAmount;
}

public void setDueAmount(double dueAmount) {
    this.dueAmount = dueAmount;
}

public PremiumMember(String id, String name, String location, String phone, String email, String gender,
                     String dob, String membershipStartDate, String trainerName, double paidAmount, String removalReason) {
    super(id, name, location, phone, email, gender, dob, membershipStartDate);
    this.trainerName = trainerName;
    this.paidAmount = paidAmount;
    this.removalReason = removalReason;
}

public String getTrainerName() {
    return trainerName;
}

public String getRemovalReason() {
    return removalReason;
}

@Override
public double getPaidAmount() {
    return paidAmount;
}

@Override
public String toString() {
    return super.toString() + String.format(
        "\nType: Premium Member\nTrainer Name: %s\nPaid Amount: %.2f\nRemoval Reason: %s",
        trainerName, paidAmount, removalReason
    );
}

}

