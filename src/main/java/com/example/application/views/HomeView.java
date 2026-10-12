package com.example.application.views;

import com.example.application.MainUI;
import com.vaadin.navigator.View;
import com.vaadin.navigator.ViewChangeListener;
import com.vaadin.shared.ui.ContentMode;
import com.vaadin.spring.annotation.SpringView;
import com.vaadin.ui.Button;
import com.vaadin.ui.ComboBox;
import com.vaadin.ui.Component;
import com.vaadin.ui.GridLayout;
import com.vaadin.ui.Label;
import com.vaadin.ui.Notification;
import com.vaadin.ui.VerticalLayout;

import java.util.Random;

@SpringView(name="", ui = MainUI.class)
public class HomeView extends VerticalLayout implements View {

    private static final int GRID_WIDTH = 50;
    private static final int GRID_HEIGHT = 50;
    private final GridLayout gridLayout;
    private final VerticalLayout verticalLayout;

    private final Random random = new Random();

    public HomeView() {
        gridLayout = new GridLayout(GRID_WIDTH, GRID_HEIGHT);

        var clearBtn = new Button("Remove children", e -> {
            gridLayout.removeAllComponents();
        });

        var addChildrenBtn = new Button("Add children", e -> {
            for (int row = 0; row < GRID_HEIGHT; row++) {
                for (int col = 0; col < GRID_WIDTH; col++) {
                    var label = new Label("[" + row + ", " + col + "]");
                    gridLayout.addComponent(label, col, row);

//                    var label = new ComboBox<String>("[" + row + ", " + col + "]");
//                    label.setItems("Item 1", "Item 2", "Item 3", "Item 4", "Item 5");
//                    gridLayout.addComponent(label, col, row);
                }
            }
        });

        var olliManipulationTestBtn = new Button("Olli test", e ->{
            for (int i = 0; i < 200; i++) {
                gridLayout.removeComponent(i, i);
                Button button1 = new Button("" + i);
                button1.setWidth(random.nextInt(200), Unit.PIXELS);
                button1.setHeight(random.nextInt(200), Unit.PIXELS);
                gridLayout.addComponent(button1, i, i);
            }
        });

        var resizeContainer = new Button("Random GridLayout width", e -> {
            gridLayout.setWidth((new Random()).nextInt(300) + 500, Unit.PIXELS);
            Notification.show("Width changed");
        });

        var resizeChildren = new Button("Random children widths", e -> {
            gridLayout.setWidth((new Random()).nextInt(300) + 500, Unit.PIXELS);
            Notification.show("Width changed");
        });

        verticalLayout = new VerticalLayout();

        var addChildrenDiv = new Button("Add children (VL)", e -> {
            for (int row = 0; row < GRID_HEIGHT; row++) {
                for (int col = 0; col < GRID_WIDTH; col++) {
                    var label = new Label("[" + row + ", " + col + "]");
                    // label.setPrimaryStyleName("v-gridlayout-slot");
//                    label.setData("x1", row);
//                    label.getElement().setProperty("y1", col);
//                    label.getElement().setProperty("x2", row);
//                    label.getElement().setProperty("y2", col);
                    verticalLayout.addComponent(label);
                }
            }
        });


        addComponents(clearBtn, addChildrenBtn, olliManipulationTestBtn, resizeContainer, resizeChildren, addChildrenDiv, gridLayout, verticalLayout);
    }

    @Override
    public void enter(ViewChangeListener.ViewChangeEvent event) {
        // Handle any view entry logic here
    }
}
