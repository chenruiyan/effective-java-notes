import java.lang.reflect.Modifier;
import java.util.Locale;
import java.util.Objects;

// Item 4  按固定规则整理内部广告代码，保留原始展示文案。
public final class AdCodes {
    // 工具类没有实例状态，防止误用。
    private AdCodes() { throw new AssertionError("No instances"); }

    public static String normalize(String raw) {
        return Objects.requireNonNull(raw).strip().toUpperCase(Locale.ROOT);
    }

    public static void main(String[] args) throws Exception {
        String code = normalize("  jp-17  ");
        if (!code.equals("JP-17")) throw new AssertionError();
        System.out.println(code);

        var ctor = AdCodes.class.getDeclaredConstructor();
        if (!Modifier.isPrivate(ctor.getModifiers())
                || AdCodes.class.getConstructors().length != 0) {
            throw new AssertionError("Unexpected public constructor");
        }
        System.out.println("public constructors = 0");
        try {
            new AdCodes();  // 在类内部，编译器允许这次调用。
        } catch (AssertionError expected) {
            if (!"No instances".equals(expected.getMessage())) throw expected;
            System.out.println("internal call rejected");
            return;
        }
        throw new AssertionError("Unexpected instance");
    }
}
