package dut.pd3.practices.practic_5;

public class Main {
    public static void main(String[] args) {
        String[] samples = {
                "abcTESTabc",
                "abcTES",
                "TTEST",
                "TETEST",
                "TESTEST",
                "hello world",
                ""
        };

        for (String sample : samples) {
            System.out.printf("\"%s\" -> %s%n", sample, TestFSM.process(sample));
        }
    }
}