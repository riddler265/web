package lab3;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Bean с историей проверок (хранится в сессии, используется через jsp:useBean). */
public class ResultsBean implements Serializable {
    public static final String ATTR = "resultsBean";

    private final List<Result> results = new CopyOnWriteArrayList<>();

    public List<Result> getResults() {
        return new ArrayList<>(results);
    }

    public void add(Result result) {
        results.add(result);
    }

    public void clear() {
        results.clear();
    }
}
