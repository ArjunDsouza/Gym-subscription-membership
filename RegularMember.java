package BLUEJ;

public class RegularMember extends GymMember {
private String referralSource;
private double paidAmount;

public RegularMember(String id, String name, String location, String phone, String email, String gender,
                     String dob, String membershipStartDate, String referralSource, double paidAmount) {
    super(id, name, location, phone, email, gender, dob, membershipStartDate);
    this.referralSource = referralSource;
    this.paidAmount = paidAmount;
}

public String getReferralSource() {
    return referralSource;
}

@Override
public double getPaidAmount() {
    return paidAmount;
}

@Override
public String toString() {
    return super.toString() + String.format(
        "\nType: Regular Member\nReferral Source: %s\nPaid Amount: %.2f",
        referralSource, paidAmount
    );
}
}

