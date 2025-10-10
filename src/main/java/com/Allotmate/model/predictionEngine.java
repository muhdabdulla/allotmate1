import java.util.*;
import java.util.stream.Collectors;

public class predictionEngine {
    private List<College> colleges;

    public predictionEngine(List<College> colleges) {
        this.colleges = colleges;
    }

    public List<College> predictColleges(int studentRank) {
        return colleges.stream()
                .filter(c -> studentRank <= c.getCutoffRank())
                .collect(Collectors.toList());
    }
}
