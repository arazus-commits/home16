package org.skypro.skyshop.model.search;
import java.util.UUID;

public interface Searchable {
    String getName();
    String getSearchTerm();
    String getСontent();

    default String getStringRepresentation() {
        return getName() + " - " + getСontent();
    }

    UUID getId();

}
