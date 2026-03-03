package org.example.repository;

import org.example.model.Post;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
@Repository
// Stub
public class PostRepository {
    private final Map<Long, Post> posts = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Map<Long, Post> all() {
        return Map.copyOf(posts);
    }

    public Post getById(long id) {
        return posts.get(id);
    }

    public Post save(Post post) {
        if (post.getId() == 0) {
            // Создание нового поста
            long newId = idGenerator.getAndIncrement();
            post.setId(newId);
            posts.put(newId, post);
        } else {
            // Обновление существующего
            if (!posts.containsKey(post.getId())) {
                return null; // POST с неизвестным ID
            }
            posts.put(post.getId(), post);
        }
        return post;
    }

    public boolean removeById(long id) {
        return posts.remove(id) != null;
    }
}
