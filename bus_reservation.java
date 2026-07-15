public class Passenger {
    int passengerId;
    String name;
    String email;
    String phone;
    int age;

    public Passenger(int passengerId, String name, String email, String phone, int age) {
        this.passengerId = passengerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.age = age;
    }

    public void displayPassenger() {
        System.out.println("Passenger ID: " + passengerId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Age: " + age);
    }
}
public class Driver {
    int driverId;
    String name;
    String phone;
    String licenseNumber;
    int experience;

    public Driver(int driverId, String name, String phone, String licenseNumber, int experience) {
        this.driverId = driverId;
        this.name = name;
        this.phone = phone;
        this.licenseNumber = licenseNumber;
        this.experience = experience;
    }

    public void displayDriver() {
        System.out.println("Driver Name: " + name);
        System.out.println("Experience: " + experience + " years");
    }
}
public class Bus {
    int busId;
    String busName;
    String busNumber;
    int totalSeats;
    boolean ac;

    public Bus(int busId, String busName, String busNumber, int totalSeats, boolean ac) {
        this.busId = busId;
        this.busName = busName;
        this.busNumber = busNumber;
        this.totalSeats = totalSeats;
        this.ac = ac;
    }

    public void displayBus() {
        System.out.println("Bus Name: " + busName);
        System.out.println("Bus Number: " + busNumber);
        System.out.println("Seats: " + totalSeats);
        System.out.println("AC: " + ac);
    }
}
public class Booking {
    int bookingId;
    Passenger passenger;
    Bus bus;
    int seatNumber;

    public Booking(int bookingId, Passenger passenger, Bus bus, int seatNumber) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.bus = bus;
        this.seatNumber = seatNumber;
    }

    public void displayBooking() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Passenger: " + passenger.name);
        System.out.println("Bus: " + bus.busName);
        System.out.println("Seat Number: " + seatNumber);
    }
}
public class ComfortIndex {
    int acRating;
    int seatSpacingRating;
    int cleanlinessRating;

    public ComfortIndex(int acRating, int seatSpacingRating, int cleanlinessRating) {
        this.acRating = acRating;
        this.seatSpacingRating = seatSpacingRating;
        this.cleanlinessRating = cleanlinessRating;
    }

    public double calculateAverage() {
        return (acRating + seatSpacingRating + cleanlinessRating) / 3.0;
    }

    public void displayRating() {
        System.out.println("Average Comfort Rating: " + calculateAverage());
    }
}
public class SmartFoodStop {
    String stopName;
    String restaurantName;
    double foodRating;

    public SmartFoodStop(String stopName, String restaurantName, double foodRating) {
        this.stopName = stopName;
        this.restaurantName = restaurantName;
        this.foodRating = foodRating;
    }

    public void displayStop() {
        System.out.println("Stop: " + stopName);
        System.out.println("Restaurant: " + restaurantName);
        System.out.println("Rating: " + foodRating);
    }
}
public class DelayPredictor {
    int delayMinutes;

    public DelayPredictor(int delayMinutes) {
        this.delayMinutes = delayMinutes;
    }

    public void showDelay() {
        System.out.println("Expected Delay: " + delayMinutes + " minutes");
    }
}
public class AutoRescueBooking {
    String alternativeBus;
    int alternativeSeat;

    public AutoRescueBooking(String alternativeBus, int alternativeSeat) {
        this.alternativeBus = alternativeBus;
        this.alternativeSeat = alternativeSeat;
    }

    public void displayAlternative() {
        System.out.println("Alternative Bus: " + alternativeBus);
        System.out.println("Seat Number: " + alternativeSeat);
    }
}
public class BusPreview {
    String interiorPhoto;
    String exteriorPhoto;

    public BusPreview(String interiorPhoto, String exteriorPhoto) {
        this.interiorPhoto = interiorPhoto;
        this.exteriorPhoto = exteriorPhoto;
    }

    public void showPreview() {
        System.out.println("Interior Photo: " + interiorPhoto);
        System.out.println("Exterior Photo: " + exteriorPhoto);
    }
}
public class PhotoCheckIn {
    String photoName;
    String caption;

    public PhotoCheckIn(String photoName, String caption) {
        this.photoName = photoName;
        this.caption = caption;
    }

    public void displayPhoto() {
        System.out.println("Photo: " + photoName);
        System.out.println("Caption: " + caption);
    }
}