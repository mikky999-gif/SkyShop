package org.skypro.skyshop.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;
import java.util.UUID;

public final class Article implements Searchable {
    private final UUID id;
    private final String articleTitle;
    private final String articleText;

    public Article(UUID historyUuid, String articleText, String articleTitle) {
        this.id = UUID.randomUUID();
        this.articleText = articleText;
        this.articleTitle = articleTitle;
    }

    @Override
    public UUID getId() {
        return id;
    }

    @JsonIgnore
    public String searchTerm() {
        return articleTitle + "\n" + articleText;
    }

    @Override
    public String getContentType() {
        return "ARTICLE";
    }

    @Override
    public String getObjectName() {
        return articleTitle;
    }

    @Override
    public String getStringRepresentation() {
        return getObjectName() + " — " + getContentType();
    }

    @Override
    public String toString() {
        return articleTitle + "\n" + articleText;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Article other)) return false;
        return articleTitle.equals(other.articleTitle);
    }

    @Override
    public int hashCode() {
        return articleTitle.hashCode();
    }

}