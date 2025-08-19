public class Basket {
    private static int count = 0;
    private String items = "";
    private int totalPrice = 0;
    private int limit;
    private double totalWeight = 0;

    public static int totalPriceInBaskets;
    public static int totalCountInBaskets;

    public static void addTotalPriceInBaskets(int price, int count) {
        totalPriceInBaskets = totalPriceInBaskets + price * count;
    }

    public static void addTotalCountInBaskets(int count) {
        totalCountInBaskets = totalCountInBaskets + count;
    }

    public static int averagePriceInBaskets() {
        return totalPriceInBaskets / totalCountInBaskets;
    }

    public static int averageCostOfTheBasket() {
        return totalPriceInBaskets / count;
    }

    public Basket() {
        increaseCount(1);
        items = "Список товаров:";
        this.limit = 10000000;
    }

    public Basket(int limit) {
        this();
        this.limit = limit;
    }

    public Basket(String items, int totalPrice) {
        this();
        this.items = this.items + items;
        this.totalPrice = totalPrice;
    }

    public static int getCount() {
        return count;
    }

    public static void increaseCount(int count) {
        Basket.count = Basket.count + count;
    }

    public void add(String name, int price) {
        add(name, price, 1);
    }

    public void add(String name, int price, int count) {
        add(name, price, count, 0.0);
    }

    public void add(String name, int price, int count, double weight) {
        boolean error = false;
        if (contains(name)) {
            error = true;
        }

        if (totalPrice + count * price >= limit) {
            error = true;
        }

        if (error) {
            System.out.println("Error occured :(");
            return;
        }
        items = items + "\n" + name + " - " +
                count + " шт. - " + weight + " кг." + price + " руб";
        totalPrice = totalPrice + count * price;
        totalWeight += weight * count;
        addTotalCountInBaskets(count);
        addTotalPriceInBaskets(price, count);
    }

    public void clear() {
        items = "";
        totalPrice = 0;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public double getTotalWeight() {
        return totalWeight;
    }

    public boolean contains(String name) {
        return items.contains(name);
    }

    public void print(String title) {
        System.out.println(title);
        if (items.isEmpty()) {
            System.out.println("Корзина пуста");
        } else {
            System.out.println(items);
        }
    }

    @Override
    public String toString() {
        return items + '\'' +
                ", totalPrice=" + totalPrice +
                ", limit=" + limit +
                ", totalWeight=" + totalWeight +
                '}';
    }
}
