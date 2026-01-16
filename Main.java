import java.util.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Appointment> appointmentList = new ArrayList<>();
        List<Barber> allBarbers = Barber.barberList();


        while (true) {

            System.out.println();
            System.out.println("----------------------");
            System.out.println("1: As a Customer ");
            System.out.println(" 2: As a Barber ");
            System.out.println("3: Exit");
            System.out.println("----------------------");
            System.out.println("Choice : ");

            int choice;
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("----------------------");
                    System.out.println("1: Book Appointment");
                    System.out.println("2: Cancel Appointment");
                    System.out.println("----------------------");
                    System.out.println("Choice : ");

                    int selectAppointment = sc.nextInt();
                    sc.nextLine();

                    switch (selectAppointment) {

                        case 1:
                            System.out.println("Enter your Name :");
                            String name = sc.nextLine();
                            Customer customer = new Customer(name);


                            BarberShop shop = null;
                            while (shop == null) {

                                System.out.println("Select Salon:");
                                System.out.println("1. BARBER 99");
                                System.out.println("2. FIRST IMPRESSION");
                                System.out.println("3. GENTLE MAN");

                                int selectShop= sc.nextInt();
                                sc.nextLine();

                                switch (selectShop) {

                                    case 1:
                                        shop = BarberShop.BARBER99;
                                        break;
                                    case 2:
                                        shop = BarberShop.FIRST_IMPRESSION;
                                        break;
                                    case 3:
                                        shop = BarberShop.GENTLE_MAN;
                                        break;

                                    default:
                                        System.out.println("Invalid Salon !");
                                }
                            }


                            Services s = null;
                            while (s == null) {
                                System.out.println("Select Service ");
                                System.out.println("1. Haircut");
                                System.out.println("2. Hair- Beard Combo");
                                System.out.println("3. Beard");
                                System.out.println("4. Facial");

                                int service = sc.nextInt();
                                sc.nextLine();

                                switch (service) {

                                    case 1:
                                        s = Services.HAIRCUT;
                                        break;
                                    case 2:
                                        s = Services.HAIR_BEARD;
                                        break;
                                    case 3:
                                        s = Services.BEARD;
                                        break;
                                    case 4:
                                        s = Services.FACIAL;
                                        break;

                                    default:
                                        System.out.println("Invalid Service !");
                                }
                            }



                            TimeSlot t = null;
                            while (t == null) {

                                System.out.println("Select Time Slot :");
                                System.out.println("1. 10:00AM");
                                System.out.println("2. 10:30AM");
                                System.out.println("3. 11:00AM");
                                System.out.println("4. 11:30AM");

                                int time = sc.nextInt();
                                sc.nextLine();

                                switch (time) {

                                    case 1:
                                        t = TimeSlot.TIME10_00;
                                        break;
                                    case 2:
                                        t = TimeSlot.TIME10_30;
                                        break;
                                    case 3:
                                        t = TimeSlot.TIME11_00;
                                        break;
                                    case 4:
                                        t = TimeSlot.TIME11_30;
                                        break;
                                    default:
                                        System.out.println("Invalid Salon");
                                }
                            }


                            int index = 1;
                            for (Barber b : allBarbers) {
                                if (b.getShop() == shop && b.getServices() == s) {
                                    System.out.println(index + ". " + b.getName() + " (ID: " + b.getId() + ")");
                                    index++;
                                }
                            }

                            System.out.println("Select Barber");
                            int barberChoice = sc.nextInt();
                            sc.nextLine();

                            Barber barber = null;
                            index = 1;

                            for (Barber b : allBarbers) {
                                if (b.getShop() == shop && b.getServices() == s ) {
                                    if (index == barberChoice) {
                                        barber = b;
                                        break;
                                    }
                                    index++;
                                }
                            }

                            if (barber == null) {
                                System.out.println("Invalid barber selection");
                                return;
                            }

                            Appointment appointment = new Appointment(customer,shop,s,t,barber);
                            appointment.bookAppointment();
                            appointmentList.add(appointment);

                            System.out.println("Appointment Booked successfully !");

                            System.out.println("-----------------------------------------------");
                            System.out.println("Your Booking Summary");
                            System.out.println(appointment.getShop());
                            System.out.println("Appointment ID : " + appointment.getAppointmentId());
                            System.out.println("Customer Name : " + customer.getName());
                            System.out.println("Service : "+ appointment.getServices());
                            System.out.println("Barber Name : "+barber.getName());
                            System.out.println("Charges : "+s.getPrice() + " Rupee");
                            System.out.println("------------------------------------------------");

                            break;

                        case 2:
                            System.out.println("Enter your Appointment ID " );
                            String cancelChoice = sc.next();
                            cancelAppointment(appointmentList,cancelChoice);
                            break;


                        case 3:
                            System.out.println("Thanks For Visiting ");
                            break;

                    }
                        break;
//                    AS A BARBER
                case 2:
                    System.out.println("------------------------------------");
                    System.out.println("1: List of your Bookings");
                    System.out.println("2: Cancel The Appointment");
                    System.out.println("------------------------------------");
                    System.out.println("Choice : ");

                    int barberChoice = sc.nextInt();
                    sc.nextLine();

                    switch (barberChoice){

                        case 1:
                            System.out.println("Enter Your ID");
                            int ID = sc.nextInt();
                            barberBookingList(appointmentList,ID);
                        break;

                        case 2:
                            System.out.println("Enter Appointment ID");
                            String cancelChoice = sc.next();
                            cancelAppointment(appointmentList,cancelChoice);
                        break;

                        default:
                            System.out.println("Invalid Choice !");

                    }

                    
            }// switch case close scope

        } // while loop close scope
    } // main method close scope


    public static void cancelAppointment(List<Appointment> appointmentList, String appointmentId) {
        Iterator<Appointment> it = appointmentList.iterator();

        while (it.hasNext()) {
            Appointment ap = it.next();

            if (ap.getAppointmentId().equals(appointmentId)) {
                ap.cancelAppointment();
                it.remove();
                System.out.println("Appointment cancelled successfully");
                return;
            }
        }
        System.out.println("Invalid Appointment ID");
    }

    public static void barberBookingList(List<Appointment> appointmentList , int id){

        boolean found = false;

        for (Appointment ap : appointmentList) {

            if (ap.getBarber().getId() == id) {

                System.out.println("---------------------------");
                System.out.println("Appointment ID :"+ ap.getAppointmentId());
                System.out.println("Customer :" + ap.getCustomer().getName());
                System.out.println("Service :"+ ap.getServices());
                System.out.println("Time Slot :" + ap.getTimeSlot());
                System.out.println("Charges :"+ap.getServices().getPrice());
                System.out.println("-----------------------------");

                found = true;
            }
            else if (!found) {
                System.out.println("No Booking Found !");
            }
        }

    }




}
