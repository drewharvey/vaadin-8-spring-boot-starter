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
import org.apache.commons.lang3.StringUtils;

@Theme("demo")
@SpringUI
public class MainUI extends UI {

    @Override
    protected void init(VaadinRequest vaadinRequest) {
        CssLayout mainLayout = new CssLayout();
        mainLayout.addStyleName("main-layout");
        setContent(mainLayout);

        // Sidebar
        CssLayout sidebar = new CssLayout();
        sidebar.addStyleName("sidebar");

        CssLayout appHeading = new CssLayout();
        appHeading.addStyleName("app-heading");
        appHeading.addComponents(new Label("V8 App"));

        CssLayout nav = new CssLayout();
        nav.addStyleName("nav");

        CssLayout user = new CssLayout();
        user.addStyleName("user");

        sidebar.addComponents(appHeading, nav, user);

        // Body
        CssLayout body = new CssLayout();
        body.addStyleName("body");

        CssLayout viewHeading = new CssLayout();
        viewHeading.addStyleName("view-heading");

        Label menuIcon = new Label(VaadinIcons.MENU.getHtml(), ContentMode.HTML);

        Label viewTitle = new Label("");
        viewTitle.addStyleName("view-title");
        viewHeading.addComponents(menuIcon, viewTitle);

        CssLayout content = new CssLayout();
        content.addStyleName("content");
        content.addComponent(new Label("Content"));

        body.addComponents(viewHeading, content);

        mainLayout.addComponents(sidebar, body);

        // navigation should match the v24 app

        // v8 views
        nav.addComponent(createNavButton("Home", "", VaadinIcons.HOME, false));

        // setup navigator
        Navigator navigator = new Navigator(this, content);
        navigator.addView("", HomeView.class);

        // update title and active nave item when view changes
        navigator.addViewChangeListener((ViewChangeListener) e -> {
            // update heading
            viewTitle.setValue(e.getNewView().getClass().getSimpleName());
            // update nav active item
            int childrenCount = nav.getComponentCount();
            for (int i = 0; i < childrenCount; i++) {
                Component child = nav.getComponent(i);
                if (child instanceof Button) {
                    Button btn = (Button) child;
                    String viewName = (String) btn.getData();
                    if (StringUtils.equalsIgnoreCase(e.getViewName(), viewName)) {
                        btn.addStyleName("active");
                    } else {
                        btn.removeStyleName("active");
                    }
                }
            }
            return true;
        });
        setNavigator(navigator);

        // setup user displayed info
        Button loginButton = new Button("Sign In", event -> getUI().getNavigator().navigateTo("login"));
        loginButton.addStyleName("login-button");
        user.addComponent(loginButton);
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