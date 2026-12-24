import java.util.regex.Pattern;

// Item 6  对比相同输入下的匹配结果和显式编译次数。
public final class CreativeIds {
    private static final String FORMAT = "AD-[0-9]{4}";
    private static final Pattern ID = Pattern.compile(FORMAT);

    private CreativeIds() { throw new AssertionError(); }

    static boolean valid(String id) {
        return ID.matcher(id).matches();
    }

    public static void main(String[] args) {
        String[] rows = {"AD-0001", "XX-0001", "AD-0420", "AD-1"};
        int compiles = 0;
        long accepted = 0;
        for (String row : rows) {
            // 对照组故意为每一行重新编译。
            Pattern eachTime = Pattern.compile(FORMAT);
            compiles++;
            boolean expected = eachTime.matcher(row).matches();
            boolean actual = valid(row);
            if (expected != actual) throw new AssertionError(row);
            if (actual) accepted++;
        }
        if (accepted != 2) throw new AssertionError();
        System.out.println("accepted = " + accepted);
        System.out.println("compile calls: " + compiles + " vs 1");
    }
}
