package org.example.service;

import org.example.model.Post;
import org.example.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.Map;
@Service
public class PostService {
    private final PostRepository repository;

    public PostService(PostRepository repository) {

        this.repository = repository;
    }

    public Map<Long, Post> all() {

        return repository.all();
    }

    public Post getById(long id) {

        return repository.getById(id);
    }

    public Post save(Post post) {

        return repository.save(post);
    }

    public boolean removeById(long id) {

        return repository.removeById(id);
    }
}