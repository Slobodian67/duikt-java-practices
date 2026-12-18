package dut.pd3.practices.practic_4.internal;

import dut.pd3.practices.practic_4.model.Product;
import dut.pd3.practices.practic_4.processing.OrderException;

/**
 * Внутрішній клас перевірки замовлень.
 * Знаходиться в пакеті internal, який НЕ експортується в module-info.java,
 * тому недоступний з інших модулів (контроль доступу).
 */
public class InternalOrderValidator {
    public static void validate(Product product) {
        if (product == null) {
            throw new OrderException("Неможливо обробити порожнє замовлення (null).");
        }
        if (product.getPrice() < 0) {
            throw new OrderException("Ціна товару не може бути від'ємною: " + product.getPrice());
        }
    }
}
