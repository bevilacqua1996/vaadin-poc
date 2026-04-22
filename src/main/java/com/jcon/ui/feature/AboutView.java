package com.jcon.ui.feature;

import com.jcon.ui.base.MainLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "about", layout = MainLayout.class)
@PageTitle("About")
public class AboutView extends VerticalLayout {

    public AboutView() {
        add(new H2("About this App"));
        add(new Paragraph("This is a Vaadin POC application."));
        setPadding(true);
    }
}
