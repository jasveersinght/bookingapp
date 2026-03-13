import java.util.*;
public class addonservice {
    private String Servicename;
    private double cost;
    public addonservice (String Servicename,double cost){
        this.Servicename = Servicename;
        this.cost = cost;
    }
public String getservicename(){
        return Servicename;
    }
    public double getcost(){
        return cost;
    }
}

class addonservicemanager{
    private Map<String,List<addonservice>>servicesByReservation;

        public addonservicemanager() {
            servicesByReservation = new HashMap<>();
        }

        public void addService(String reservationId, addonservice service) {

            servicesByReservation.putIfAbsent(reservationId, new ArrayList<>());

            servicesByReservation.get(reservationId).add(service);
        }

        public double calculateTotalServiceCost(String reservationId) {

            double total = 0;

            List<addonservice> services = servicesByReservation.get(reservationId);

            if (services != null) {
                for (addonservice s : services) {
                    total += s.getcost();
                }
            }

            return total;
        }
    }

class UseCase7AddOnServiceSelection {

    public static void main(String[] args) {

        addonservicemanager manager = new addonservicemanager();

        String reservationId = "Single-1";

        addonservice breakfast = new addonservice("Breakfast", 500);
        addonservice spa = new addonservice("Spa", 800);
        addonservice pickup = new addonservice("Airport Pickup", 200);

        manager.addService(reservationId, breakfast);
        manager.addService(reservationId, spa);
        manager.addService(reservationId, pickup);


        double totalCost = manager.calculateTotalServiceCost(reservationId);

        System.out.println("Add-On Service Selection");
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Total Add-On Cost: " + totalCost);
    }
}

