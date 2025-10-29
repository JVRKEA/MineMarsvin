import java.util.Comparator;

public class MarsvinFoder implements Comparator<Marsvin> {
    @Override
    public int compare(Marsvin m1, Marsvin m2) {
        return Integer.compare(m1.getDailyFood(), m2.getDailyFood());
    }
}