package practice;

public class electricity {
    String name;
    int meterNo;
    int Consumedunits;

    void calculateBill(String name, int meterNo, int Consumedunits) {
        System.out.println("bill: " + Consumedunits * 7);
    }
}
