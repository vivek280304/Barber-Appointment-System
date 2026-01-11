import java.util.UUID;

public class Appointment {

    private String appointmentId;
    private Customer customer;
    private  Services services;
    private TimeSlot timeSlot;
    private BarberShop shop;
    private boolean isOccupied;
    private Barber barber;

public Appointment(Customer customer , BarberShop shop , Services services , TimeSlot timeSlot ,  Barber barber){

    this.appointmentId = UUID.randomUUID().toString();
    this.customer = customer;
    this.services = services;
    this.timeSlot = timeSlot;
    this.shop = shop;
    this.isOccupied = false;
    this.barber = barber;
}
    public Customer getCustomer() {
        return customer;
    }

    public BarberShop getShop() {
        return shop;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }

    public Services getServices() {
        return services;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public Barber getBarber() {
        return barber;
    }

    public void bookAppointment(){

        if (!isOccupied&&barber.isAvailable(timeSlot)) {
            isOccupied = true;
            System.out.println(
                    "Appointment booked with Barber: " + barber.getName()
            );
            barber.bookSlot(timeSlot);

        } else {
            System.out.println("Time slot already occupied.");
        }

    }

    public void cancelAppointment() {

        if (!isOccupied) {
            System.out.println("Appointment is already cancelled or not booked.");
            return;
        }

        isOccupied = false;
        System.out.println(
                "Appointment cancelled successfully for Barber: " + barber.getName()
        );
        barber.cancleSlot(timeSlot);
    }


}
