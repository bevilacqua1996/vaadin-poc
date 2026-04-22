package com.jcon.ui.feature;

import com.jcon.ui.components.BookingForm;
import com.jcon.ui.components.SelectedDatesList;
import com.jcon.ui.base.MainLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "", layout = MainLayout.class)
@PageTitle("Booking system")
public class MainView extends VerticalLayout {
    public MainView() {
        add(new H1("Booking system"));

        var bookingForm = new BookingForm();
        var selectedDates = new SelectedDatesList();

        bookingForm.addDateAddedListener(event -> {
            selectedDates.addDate(event.getDate(), event.getDescription());
        });

        add(bookingForm, selectedDates);
    }
}
