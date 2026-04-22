package com.jcon.components;

import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;

import java.time.LocalDate;

public class BookingForm extends HorizontalLayout {

    private final DatePicker datePicker = new DatePicker("Select booking date");
    private final TextField description = new TextField("Description");
    private final Button add = new Button("Add Date");

    public BookingForm() {
        datePicker.setMin(LocalDate.now());
        datePicker.setWidth("260px");

        description.setPlaceholder("Enter booking description");
        description.setWidthFull();

        setWidthFull();
        setAlignItems(FlexComponent.Alignment.END);

        add(datePicker, description, add);
        expand(description);

        add.addClickListener(e -> {
            var value = datePicker.getValue();
            if (value != null) {
                fireEvent(new DateAddedEvent(this, value, description.getValue()));
                datePicker.clear();
                description.clear();
            }
        });
    }

    public static class DateAddedEvent extends ComponentEvent<BookingForm> {
        private final LocalDate date;
        private final String description;

        public DateAddedEvent(BookingForm source, LocalDate date, String description) {
            super(source, false);
            this.date = date;
            this.description = description;
        }

        public LocalDate getDate() { return date; }
        public String getDescription() { return description; }
    }

    public void addDateAddedListener(ComponentEventListener<DateAddedEvent> listener) {
        addListener(DateAddedEvent.class, listener);
    }
}
