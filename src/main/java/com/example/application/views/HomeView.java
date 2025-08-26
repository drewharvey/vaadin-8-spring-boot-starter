package com.example.application.views;

import com.example.application.MainUI;
import com.vaadin.navigator.View;
import com.vaadin.navigator.ViewChangeListener;
import com.vaadin.shared.ui.ContentMode;
import com.vaadin.spring.annotation.SpringView;
import com.vaadin.ui.Label;
import com.vaadin.ui.VerticalLayout;

@SpringView(name="", ui = MainUI.class)
public class HomeView extends VerticalLayout implements View {

    public HomeView() {
        Label info = new Label("Welcome home!");
        addComponents(info);
    }

    @Override
    public void enter(ViewChangeListener.ViewChangeEvent event) {
        // Handle any view entry logic here
    }
}
