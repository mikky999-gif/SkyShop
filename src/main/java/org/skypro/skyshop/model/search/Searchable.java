package org.skypro.skyshop.model.search;

import java.util.UUID;

public interface Searchable {

    String searchTerm();
    String getContentType();
    String getObjectName();

    UUID getId();

    default String getStringRepresentation() {
        return getObjectName() + " - " + getContentType();
    }





}