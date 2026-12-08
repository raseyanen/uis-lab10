package uis.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Научная публикация сотрудника(ов) кафедры. */
public class Publication {
    private final int id;
    private final String title;
    private final int year;
    private final String journal;
    private final List<Teacher> authors = new ArrayList<>();

    public Publication(int id, String title, int year, String journal, Teacher firstAuthor) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.journal = journal;
        this.authors.add(firstAuthor);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public String getJournal() {
        return journal;
    }

    public List<Teacher> getAuthors() {
        return Collections.unmodifiableList(authors);
    }

    public void addAuthor(Teacher teacher) {
        if (!authors.contains(teacher)) {
            authors.add(teacher);
        }
    }
}
