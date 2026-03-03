package org.example;

import org.example.controller.PostController;
import org.example.service.PostService;
import org.example.servlet.MainServlet;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        final var context = new AnnotationConfigApplicationContext(MainServlet.class);

        final var service = context.getBean(PostService.class);
        final var controller = context.getBean(PostController.class);

        final var isSame = service == context.getBean(PostService.class);
    }
}
