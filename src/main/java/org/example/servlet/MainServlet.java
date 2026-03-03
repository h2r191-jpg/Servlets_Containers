package org.example.servlet;

import org.example.controller.PostController;
import org.example.util.RoutingUtils;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Configuration
@ComponentScan("org.example")
public class MainServlet extends HttpServlet {
    private PostController controller;

    @Override
    public void init() {
        var context = new AnnotationConfigApplicationContext(MainServlet.class);
        controller = context.getBean(PostController.class);
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {
// Убираем контекст приложения из пути
        final var path = req.getRequestURI().replaceFirst(req.getContextPath(), "");
        final var method = req.getMethod();

        if ("GET".equals(method)) {
            if (RoutingUtils.API_POSTS.equals(path)) {
                controller.all(resp);
                return;
            }
            if (path.matches(RoutingUtils.API_POSTS_ID_REGEX)) {
                final var id = extractId(path);
                controller.getById(id, resp);
                return;
            }
        } else if ("POST".equals(method)) {
            if (RoutingUtils.API_POSTS.equals(path)) {
                controller.save(req.getReader(), resp);
                return;
            }
        } else if ("DELETE".equals(method)) {
            if (path.matches(RoutingUtils.API_POSTS_ID_REGEX)) {
                final var id = extractId(path);
                controller.removeById(id, resp);
                return;
            }
        }

        resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
    }

    private long extractId(String path) {

        return Long.parseLong(path.substring(path.lastIndexOf('/') + 1));
    }
}