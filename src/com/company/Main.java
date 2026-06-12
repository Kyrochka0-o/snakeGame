package com.company;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        View view = new View();
        View2 view2 = new View2();
        Controller controller = new Controller();
        controller.setView(view);
        view.setView2(view2);
        view.setController(controller);
        view2.setController(controller);
        controller.start();
    }
}
