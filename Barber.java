import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Barber {

    private static int count = 50;
    private final int id;
    private final String name;
    private final Services services;
    private final BarberShop shop;



   public Barber( String name , Services services , BarberShop shop){

       this.id = ++count;
       this.name = name;
       this.services = services;
       this.shop = shop;

   }

    public BarberShop getShop() {
        return shop;
    }

    public Services getServices() {
        return services;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    Set<TimeSlot> bookedSlot = new HashSet<>();

    public boolean isAvailable(TimeSlot timeSlot){

        return !bookedSlot.contains(timeSlot);
    }

    public void bookSlot(TimeSlot slot) {
        bookedSlot.add(slot);
    }
    public void cancleSlot(TimeSlot slot){
        bookedSlot.remove(slot);
    }


    public static List<Barber> barberList() {

        ArrayList<Barber> barbersList = new ArrayList<>();

        barbersList.add(new Barber( "AYUSH",Services.HAIRCUT,BarberShop.BARBER99));
        barbersList.add(new Barber( "GOLU",Services.BEARD,BarberShop.BARBER99));
        barbersList.add(new Barber( "MANAS",Services.HAIR_BEARD,BarberShop.BARBER99));
        barbersList.add(new Barber( "RANJIT",Services.FACIAL,BarberShop.BARBER99));

        barbersList.add(new Barber("RAJ",Services.HAIRCUT,BarberShop.FIRST_IMPRESSION));
        barbersList.add(new Barber("NITIN",Services.BEARD,BarberShop.FIRST_IMPRESSION));
        barbersList.add(new Barber("VIKASH",Services.HAIR_BEARD,BarberShop.FIRST_IMPRESSION));
        barbersList.add(new Barber("ANURAG",Services.FACIAL,BarberShop.FIRST_IMPRESSION));


        barbersList.add(new Barber("ANUJ",Services.HAIRCUT,BarberShop.GENTLE_MAN));
        barbersList.add(new Barber( "ASMIT",Services.BEARD,BarberShop.GENTLE_MAN));
        barbersList.add(new Barber("AMAN",Services.HAIR_BEARD,BarberShop.GENTLE_MAN));
        barbersList.add(new Barber( "ANWAR",Services.FACIAL,BarberShop.GENTLE_MAN));

        return barbersList;
    }

}
