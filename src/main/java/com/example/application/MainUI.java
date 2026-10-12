package com.example.application;

import com.example.application.views.HomeView;
import com.vaadin.annotations.Theme;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.navigator.Navigator;
import com.vaadin.navigator.ViewChangeListener;
import com.vaadin.server.VaadinRequest;
import com.vaadin.shared.ui.ContentMode;
import com.vaadin.spring.annotation.SpringUI;
import com.vaadin.ui.Button;
import com.vaadin.ui.Component;
import com.vaadin.ui.CssLayout;
import com.vaadin.ui.Label;
import com.vaadin.ui.UI;
import com.vaadin.ui.VerticalLayout;
import org.apache.commons.lang3.StringUtils;

@Theme("demo")
@SpringUI
public class MainUI extends UI {

    @Override
    protected void init(VaadinRequest vaadinRequest) {
        VerticalLayout mainLayout = new VerticalLayout();
//        mainLayout.addStyleName("main-layout");
        setContent(mainLayout);

        // navigation should match the v24 app

        // v8 views

        // setup navigator
        Navigator navigator = new Navigator(this, mainLayout);
        navigator.addView("", HomeView.class);
        setNavigator(navigator);

        // setup user displayed info
//        Button loginButton = new Button("Sign In", event -> getUI().getNavigator().navigateTo("login"));
//        loginButton.addStyleName("login-button");
//        user.addComponent(loginButton);
    }

    private Button createNavButton(String text, String route, VaadinIcons icon, boolean isExternal) {
        Button btn = new Button(text);
        btn.addStyleName("nav-button");
        btn.setIcon(icon);
        btn.setData(route); // for tracking active nav item
        btn.addClickListener(e -> getNavigator().navigateTo(route));

        return btn;
    }

}