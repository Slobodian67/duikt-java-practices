package dut.pd3.practices.practic_5;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

class TestFSMTest {

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            // Базові кейси з умови
            "abcTESTabc, F",
            "abcTES, 3",
            "TEST, F",
            "T, 1",
            "TE, 2",
            "TES, 3",

            // Відсутність збігів
            "abcdef, S",
            "test, S",      // інший регістр
            "TeSt, S",      // змішаний регістр
            "12345, S",
            "TESX, S",      // перервана послідовність

            // Кейси із зірочкою (*) — повторна літера 'T' перед/всередині "TEST"
            "TTEST, F",     // подвійна 'T' на початку
            "TTTEST, F",    // потрійна 'T'
            "TETEST, F",    // 'TE' обривається на 'T', яка є початком "TEST"
            "TETETEST, F",  // багаторазовий префікс 'TE'
            "TSETEST, F",   // збій після 'T' перед "TEST"
            "TEEST, 1",     // зайва 'E' всередині
            "abcTTESTxyz, F",
            "abcTETESTxyz, F",
            "TESTTEST, F"
    })
    @DisplayName("Параметризована перевірка скінченного автомата TEST")
    void testFSMTransitions(String input, String expectedState) {
        Assertions.assertEquals(expectedState, TestFSM.process(input));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Перевірка null та порожнього рядка")
    void testNullAndEmpty(String input) {
        Assertions.assertEquals("S", TestFSM.process(input));
    }
}