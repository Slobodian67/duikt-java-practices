module dut.pd3.practices {
    requires static lombok;
    requires javafaker;

    // Експортуємо практичні 1, 2, 3, 5
    exports dut.pd3.practices.practic_1;
    exports dut.pd3.practices.practic_2;
    exports dut.pd3.practices.practic_3;
    exports dut.pd3.practices.practic_5;

    // Практична 4: експортуємо лише публічні пакети (моделі, обробку та Main)
    exports dut.pd3.practices.practic_4;
    exports dut.pd3.practices.practic_4.model;
    exports dut.pd3.practices.practic_4.processing;

    // Внутрішній пакет dut.pd3.practices.practic_4.internal НЕ експортується!
    // Це демонструє контроль доступу між модулями (інкапсуляцію на рівні модуля).
}
