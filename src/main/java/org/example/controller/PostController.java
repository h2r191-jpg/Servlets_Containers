package org.example.controller;

import com.google.gson.Gson;
import org.example.service.PostService;
import org.springframework.stereotype.Controller;

import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

@Controller
public class PostController {
	private static final String APPLICATION_JSON = "application/json;charset=UTF-8";
	private final PostService service;
	private final Gson gson = new Gson();

	public PostController(PostService service) {

		this.service = service;
	}

	public void all(HttpServletResponse resp) throws IOException {
		writeJsonResponse(resp, service.all());
	}

	public void getById(long id, HttpServletResponse resp) throws IOException {
		final var post = service.getById(id);
		if (post != null) {
			writeJsonResponse(resp, post);
		} else {
			resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
		}
	}

	public void save(BufferedReader reader, HttpServletResponse resp) throws IOException {
		final var post = gson.fromJson(reader, org.example.model.Post.class);
		final var saved = service.save(post);
		if (saved != null) {
			writeJsonResponse(resp, saved);
		} else {
			resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
		}
	}

	public void removeById(long id, HttpServletResponse resp) throws IOException {
		if (service.removeById(id)) {
			resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
		} else {
			resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
		}
	}

	private void writeJsonResponse(HttpServletResponse resp, Object data) throws IOException {
		resp.setContentType(APPLICATION_JSON);
		try (PrintWriter writer = resp.getWriter()) {
			gson.toJson(data, writer);
		}
	}
}