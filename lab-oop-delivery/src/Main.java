import java.time.LocalTime;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Product milk = new Product("1", "Молоко");
        Product bread = new Product("2", "Хлеб");

        Supplier supplier = new Supplier("Поставщик-1");
        supplier.addStock(milk, 3);
        supplier.addStock(bread, 5);

        Warehouse dayW = new Warehouse("DAY-W1", new Coordinates(10, 10), LocalTime.of(8, 0), LocalTime.of(22, 0), false);
        Warehouse nightW = new Warehouse("NIGHT-W2", new Coordinates(20, 20), LocalTime.of(21, 0), LocalTime.of(5, 0), false);
        Warehouse fullW = new Warehouse("24x7-W3", new Coordinates(50, 50), LocalTime.MIDNIGHT, LocalTime.MIDNIGHT, true);

        System.out.println("ПРОВЕРКА ГРАФИКОВ СКЛАДОВ");
        assert !dayW.isOpen(LocalTime.of(23, 0));
        assert nightW.isOpen(LocalTime.of(21, 0));
        assert nightW.isOpen(LocalTime.of(23, 30));
        assert nightW.isOpen(LocalTime.of(2, 0));
        assert nightW.isOpen(LocalTime.of(5, 0));
        assert !nightW.isOpen(LocalTime.of(12, 0));
        assert fullW.isOpen(LocalTime.of(3, 15));
        System.out.println("Графики OK.");

        System.out.println("ПОПОЛНЕНИЕ СКЛАДА DAY-W1");
        dayW.replenishFrom(supplier, milk, 10);
        dayW.replenishFrom(supplier, bread, 2);
        System.out.println("Остатки DAY-W1: молоко=" + dayW.getStock(milk) + ", хлеб=" + dayW.getStock(bread));
        assert dayW.getStock(milk) == 3;
        assert dayW.getStock(bread) == 2;

        System.out.println("СМЕНЫ И НЕЯВКА КУРЬЕРА");
        Picker picker = new Picker("P1", "Иван");
        Courier reliableCourier = new Courier("C1", "Пётр", new Coordinates(10, 10), 0.0);
        Courier flakyCourier = new Courier("C2", "Олег", new Coordinates(10, 10), 1.0); 

        picker.startShift(4);
        boolean c1Came = reliableCourier.attendShift(4, new Random(1));
        boolean c2Came = flakyCourier.attendShift(4, new Random(1));
        System.out.println("Пётр вышел: " + c1Came + " | баланс: " + reliableCourier.getBalance());
        System.out.println("Олег вышел: " + c2Came + " | баланс (после штрафа): " + flakyCourier.getBalance());
        assert c1Came;
        assert !c2Came;
        assert flakyCourier.getBalance() == -500;

        dayW.addWorker(picker);
        dayW.addWorker(reliableCourier);

        System.out.println("ЗАКАЗ 1: УСПЕШНАЯ ДОСТАВКА И ВОЗВРАТ");
        User user = new User("U1", "Артур", new Coordinates(13, 14));
        Order order1 = user.createOrder("ORD-1");
        order1.addItem(milk, 1);
        order1.addItem(milk, 2); 
        order1.addItem(bread, 1);
        assert order1.getItems().get(milk) == 3;

        LocalTime daytime = LocalTime.of(12, 0);
        List<Warehouse> warehouses = List.of(dayW, nightW, fullW);
        Warehouse best = warehouses.stream()
                .filter(w -> w.isOpen(daytime))
                .min((a, b) -> Long.compare(a.estimateSeconds(order1), b.estimateSeconds(order1)))
                .orElseThrow();
        System.out.println("Лучший открытый склад в " + daytime + ": " + best.getId());
        System.out.println("Статус ORD-1: " + order1.getStatus());

        boolean accepted = best.acceptOrder(order1, daytime, false);
        assert accepted;
        System.out.println("Статус ORD-1: " + order1.getStatus());
        assert order1.getStatus() == OrderStatus.DELIVERING;
        assert reliableCourier.isBusy();

        reliableCourier.finishDelivery(best.getLocation());
        System.out.println("Статус ORD-1: " + order1.getStatus() + " | курьер в пути обратно: " + reliableCourier.isBusy());
        reliableCourier.returCourier(best.getLocation());
        assert order1.getStatus() == OrderStatus.RETURNING;
        assert reliableCourier.isBusy();

        reliableCourier.finishReturn();
        System.out.println("Курьер вернулся. Свободен: " + reliableCourier.isAvailable());
        assert !reliableCourier.isBusy();

        System.out.println("ЗАКАЗ 2: ОТМЕНА КЛИЕНТОМ ПРИ НЕХВАТКЕ");
        Order order2 = user.createOrder("ORD-2");
        order2.addItem(milk, 1);
        boolean accepted2 = dayW.acceptOrder(order2, daytime, true);
        assert !accepted2;
        assert order2.getStatus() == OrderStatus.CANCELLED;

        System.out.println("ЗАКАЗ 3: ПОПЫТКА ЗАКАЗА НА ЗАКРЫТЫЙ СКЛАД");
        Order order3 = user.createOrder("ORD-3");
        order3.addItem(bread, 1);
        boolean accepted3 = dayW.acceptOrder(order3, LocalTime.of(23, 0), false);
        assert !accepted3;

        System.out.println("ЗАВЕРШЕНИЕ СМЕН");
        picker.endShift();
        reliableCourier.endShift();
        System.out.println("Баланс " + picker.getName() + ": " + picker.getBalance() + " р");
        System.out.println("Баланс " + reliableCourier.getName() + ": " + reliableCourier.getBalance() + " р");
        assert picker.getBalance() == 1200;
        assert reliableCourier.getBalance() == 1200;

        System.out.println("ВСЕ ПРОВЕРКИ ПРОЙДЕНЫ (OK)");
    }
}