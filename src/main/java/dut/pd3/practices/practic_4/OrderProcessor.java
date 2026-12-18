package dut.pd3.practices.practic_4;

public class OrderProcessor<T extends Product> {
    public void processOrder(T product) {
        if (product == null) {
            throw new OrderException("Неможливо обробити порожнє замовлення (null).");
        }
        System.out.println("[" + Thread.currentThread().getName() + "] Оброблено: " + product);
    }
}
