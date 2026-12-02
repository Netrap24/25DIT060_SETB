package kitchen.model;
public class DineInCounter extends Counter {
    public DineInCounter(String[] item, DaySales sales) {
        super("Dine-in",item,sales);
        }
        public int extraCharge() {
            return 20;
        }
}