package Exercise11;

public class RegularUser extends RegisteredUsers {

    public RegularUser(String fullName, String emailAddress, String dateOfBirth,
                       String cardNumber, String cardExpiryDate, String cardProvider,
                       String cvv, String userType, String[] lastThreeTrips) {
        super(fullName, emailAddress, dateOfBirth, cardNumber, cardExpiryDate,
                cardProvider, cvv, userType, lastThreeTrips);
    }

    public double calculateFare(double baseFare) {
        return super.calculateFare(baseFare);
    }

    public void displayUserType() {
        System.out.println("Regular User");
    }
}
