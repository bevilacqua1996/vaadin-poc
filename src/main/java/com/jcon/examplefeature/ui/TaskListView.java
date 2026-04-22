package com.jcon.examplefeature.ui;

import com.jcon.base.ui.MainLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "tasks", layout = MainLayout.class)
@PageTitle("Tasks")
public class TaskListView extends VerticalLayout {

    public TaskListView() {
        add(new H2("Task List"));
        setPadding(true);
    }
}
