package academy.kata.abalashov.model;

import java.io.Serializable;

public record User(
    Long id,
    String name,
    String lastName,
    Byte age
) implements Serializable {

}
