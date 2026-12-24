import java.util.ArrayList;
import java.util.List;

// Item 2  构建投放计划。出价上限和日预算都以整数日元计。
public final class Campaign {
    private final long dailyYen, maxBidYen;
    private final List<String> regions;

    private Campaign(Builder b) {
        dailyYen = b.dailyYen;
        maxBidYen = b.maxBidYen;
        regions = List.copyOf(b.regions);
        if (maxBidYen > dailyYen) {
            throw new IllegalArgumentException("maxBidYen exceeds dailyYen");
        }
    }

    public static final class Builder {
        private final long dailyYen;
        private long maxBidYen = 1;
        private final List<String> regions = new ArrayList<>();

        public Builder(long dailyYen) {
            if (dailyYen < 1) throw new IllegalArgumentException("dailyYen");
            this.dailyYen = dailyYen;
        }

        public Builder maxBidYen(long bid) {
            if (bid < 1) throw new IllegalArgumentException("maxBidYen");
            maxBidYen = bid;
            return this;
        }

        public Builder region(String region) {
            if (region == null || region.isBlank()) {
                throw new IllegalArgumentException("region");
            }
            regions.add(region);
            return this;
        }

        public Campaign build() { return new Campaign(this); }
    }

    public static void main(String[] args) {
        Builder b = new Builder(5000).maxBidYen(80).region("Tokyo");
        Campaign first = b.build();
        Campaign second = b.region("Osaka").build();
        if (!first.regions.equals(List.of("Tokyo"))
                || second.regions.size() != 2) throw new AssertionError();
        System.out.println(first.regions + " / " + second.regions);

        try {
            new Builder(50).maxBidYen(80).build();
            throw new AssertionError("Accepted an invalid campaign");
        } catch (IllegalArgumentException expected) {
            System.out.println(expected.getMessage());
        }
    }
}
