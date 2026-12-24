/**
 * Effective Java 第 2 章 Item 1 的独立练习（原创示例）。
 * 在 JDK 11 或更高版本中运行 java Bid.java 即可。无需启用断言。
 * 练习约定 1 日元 = 1_000_000 微日元。这里仅处理整数金额。
 */
public final class Bid {
    private final long micros;

    private Bid(long micros) {
        if (micros < 0) throw new IllegalArgumentException("Negative bid");
        this.micros = micros;
    }

    public static Bid ofYen(long yen) {
        return ofMicros(Math.multiplyExact(yen, 1_000_000L));
    }

    public static Bid ofMicros(long micros) {
        return new Bid(micros);
    }

    public long micros() { return micros; }

    // 练习用的简单校验，结果与预期不符时以非零状态退出。
    private static void check(boolean passed, String label) {
        if (!passed) throw new AssertionError(label);
        System.out.println("PASS  " + label);
    }

    public static void main(String[] args) {
        Bid a = Bid.ofYen(3);
        Bid b = Bid.ofMicros(3_000_000);
        check(a.micros() == b.micros(), "3 yen = 3,000,000 micro-yen");
        check(a != b, "The current implementation allocates two objects");
        check(Bid.ofMicros(3).micros() == 3, "3 micro-yen stays 3 micro-yen");
        check(Bid.ofYen(0).micros() == 0, "Zero is accepted");

        try {
            Bid.ofMicros(-1);
            throw new AssertionError("Negative bid accepted");
        } catch (IllegalArgumentException expected) {
            System.out.println("PASS  Negative bid rejected");
        }

        try {
            Bid.ofYen(Long.MAX_VALUE);
            throw new AssertionError("Overflow was not detected");
        } catch (ArithmeticException expected) {
            System.out.println("PASS  Overflow detected");
        }

        Boolean x = Boolean.valueOf(true);
        Boolean y = Boolean.valueOf(true);
        check(x == y, "Boolean.valueOf(true) reuses Boolean.TRUE");
        // 进阶练习：只为金额 0 复用一个实例，然后比较两次 ofYen(0) 的结果。
        // 引用比较在这里用于观察实例是否复用。业务代码请按明确的金额语义比较。
    }
}
