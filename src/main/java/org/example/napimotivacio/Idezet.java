package org.example.napimotivacio;

public class Idezet {
    private String quote;
    private String author;

    public Idezet(String quote, String author) {
        setQuote(quote);
        setAuthor(author);
    }

    public String getQuote() {
        return quote;
    }

    public void setQuote(String quote) {
        this.quote = quote;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return "Quote{" +
                "quote='" + getQuote() + '\'' +
                ", author='" + getAuthor() + '\'' +
                '}';
    }
}
