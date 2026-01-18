package software.ulpgc.kata6.arquitecture.io;

import software.ulpgc.kata6.arquitecture.model.Movie;

import java.util.stream.Stream;

public interface Store {
    Stream<Movie> movies();
}
