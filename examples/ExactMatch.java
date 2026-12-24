import java.io.*;
import java.util.function.BiPredicate;

// Item 3  无状态的精确匹配规则。调用方依赖接口。
public enum ExactMatch implements BiPredicate<String, String> {
    INSTANCE;

    @Override public boolean test(String query, String keyword) {
        return query.equals(keyword);
    }

    static boolean eligible(BiPredicate<String, String> rule) {
        return rule.test("Java", "java");
    }

    public static void main(String[] args) throws Exception {
        ExactMatch rule = ExactMatch.INSTANCE;
        boolean exact = eligible(rule);
        boolean ignoreCase = eligible(String::equalsIgnoreCase);
        if (exact || !ignoreCase) throw new AssertionError();
        System.out.println(exact + " / " + ignoreCase);

        // 仅回读本程序刚写入的枚举常量。
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {
            out.writeObject(rule);
        }
        try (ObjectInputStream in = new ObjectInputStream(
                new ByteArrayInputStream(bytes.toByteArray()))) {
            boolean same = rule == in.readObject();
            if (!same) throw new AssertionError();
            System.out.println("same instance = " + same);
        }
    }
}
