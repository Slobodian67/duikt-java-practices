package dut.pd3.practices.practic_4.processing;

import dut.pd3.practices.practic_4.internal.InternalOrderValidator;
import dut.pd3.practices.practic_4.model.Product;

public class OrderProcessor<T extends Product> {
    public void processOrder(T product) {
        InternalOrderValidator.validate(product);
        System.out.println("[" + Thread.currentThread().getName() + "] Оброблено: " + product);
    }
}
