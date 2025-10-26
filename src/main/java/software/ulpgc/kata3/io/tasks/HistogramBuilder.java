package software.ulpgc.kata3.io.tasks;

import software.ulpgc.kata3.model.Histogram;
import software.ulpgc.kata3.model.Movie;

import java.awt.*;
import java.util.function.Function;
import java.util.List;
public class HistogramBuilder {
    private final Function<Movie,Integer> function;

    public HistogramBuilder(Function<Movie, Integer> function) {
        this.function = function;
    }

    public Histogram build(List<Movie> movies) {
        Histogram histogram = new Histogram();
        for (Movie movie : movies) {
            histogram.add((int) function.apply(movie));
        }
        return  histogram;
    }
}
