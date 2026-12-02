package kitchen.model;
public class OnlineCounter extends Counter {
    public OnlineCounter(DaySales sales,String[] item) {
        super("Online",item,sales);
        }
        public int extraCharge() {
            return 40;
        }
}