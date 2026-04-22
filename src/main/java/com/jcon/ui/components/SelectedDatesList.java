package com.jcon.ui.components;

import com.vaadin.flow.component.html.ListItem;
import com.vaadin.flow.component.html.UnorderedList;

import java.time.LocalDate;

public class SelectedDatesList extends UnorderedList {

    public SelectedDatesList() {
        // empty constructor
    }

    public void addDate(LocalDate date, String description) {
        var text = date.toString();
        if (description != null && !description.isBlank()) {
            text = text + " - " + description;
        }
        add(new ListItem(text));
    }

    public void clearDates() {
        removeAll();
    }
}
