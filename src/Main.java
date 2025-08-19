public class Main {
    public static void main(String[] args) {
        Arithmetic arithmetic = new Arithmetic(13, 17);
        System.out.println(arithmetic.sum() + "\n" + arithmetic.multiplication() + "\n" + arithmetic.max() + "\n" + arithmetic.min());

        Basket basket = new Basket();
        basket.add("Молоко", 78);
        basket.add("Шоколад", 120, 3);
        basket.add("Цемент", 700, 30, 50);

        System.out.println(basket);
    }
}