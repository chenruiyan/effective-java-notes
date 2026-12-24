import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;

// Item 5  用精确匹配演示不同地区的词表，示例词均为虚构。
public final class AdReview {
    private final Predicate<String> blocked;

    public AdReview(Predicate<String> blocked) {
        this.blocked = Objects.requireNonNull(blocked);
    }

    public boolean accepts(String text) {
        return !blocked.test(text);
    }

    public static AdReview from(Supplier<? extends Set<String>> source) {
        Set<String> snapshot = Set.copyOf(source.get());
        return new AdReview(snapshot::contains);
    }

    public static void main(String[] args) {
        AdReview a = AdReview.from(() -> Set.of("demo", "sample"));
        AdReview b = AdReview.from(() -> Set.of("test"));
        AdReview fake = new AdReview(word -> true);

        if (a.accepts("demo") || !b.accepts("demo")
                || fake.accepts("demo")) throw new AssertionError();
        System.out.println(a.accepts("demo") + " / " + b.accepts("demo")
                + " / " + fake.accepts("demo"));
    }
}
