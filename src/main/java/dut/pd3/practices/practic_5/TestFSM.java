package dut.pd3.practices.practic_5;

/**
 * Скінченний автомат (FSM) для розпізнавання підрядка "TEST" у вхідному рядку.
 *
 * Стани:
 *   "S" - початковий стан (збігів немає)
 *   "1" - знайдено 'T'
 *   "2" - знайдено "TE"
 *   "3" - знайдено "TES"
 *   "F" - фінальний стан (знайдено "TEST")
 *
 * Виправлення для завдання із зірочкою (*):
 *   У наївній реалізації при невідповідності символу стан скидається в "S".
 *   Через це рядки на кшталт "TTEST", "TETEST", "TESTEST" (де всередині
 *   зустрічається повторний символ 'T') не розпізнаються!
 *   У виправленій версії:
 *     - у стані "1" при символі 'T' залишаємось у стані "1" (бо це новий початок "TEST")
 *     - у стані "2" при символі 'T' переходимо у стан "1" (а не "S")
 *     - у стані "3" при символі 'T' переходимо у стан "F" (завершуємо "TEST")
 *     - у стані "F" залишаємось у стані "F" (підрядок уже знайдено)
 */
public class TestFSM {

    public static String process(String input) {
        if (input == null || input.isEmpty()) {
            return "S";
        }

        String state = "S";

        for (char c : input.toCharArray()) {
            switch (state) {
                case "S":
                    if (c == 'T') {
                        state = "1";
                    }
                    break;

                case "1":
                    if (c == 'E') {
                        state = "2";
                    } else if (c == 'T') {
                        state = "1"; // виправлення для "TTEST"
                    } else {
                        state = "S";
                    }
                    break;

                case "2":
                    if (c == 'S') {
                        state = "3";
                    } else if (c == 'T') {
                        state = "1"; // виправлення для "TETEST"
                    } else {
                        state = "S";
                    }
                    break;

                case "3":
                    if (c == 'T') {
                        state = "F";
                    } else {
                        state = "S";
                    }
                    break;

                case "F":
                    // Залишаємось у фінальному стані F
                    break;

                default:
                    state = "S";
                    break;
            }

            if (state.equals("F")) {
                break;
            }
        }

        return state;
    }
}
