package ru.netology.repository;

import org.springframework.stereotype.Repository;
import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;
import ru.netology.model.PostDTO;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class PostRepositoryStubImpl implements PostRepository {
    private final AtomicLong idCounter = new AtomicLong(1);
    private final ConcurrentHashMap<Long, Post> posts;

    public PostRepositoryStubImpl() {
        this.posts = new ConcurrentHashMap<>();
    }

    public List<PostDTO> all() {
        return posts.values().stream()
                .filter(post -> !post.isRemoved())
                .map(PostDTO::new)
                .collect(Collectors.toList());
    }

    public List<Post> allService() {
        return new ArrayList<>(posts.values());
    }


    public Optional<PostDTO> getById(long id) {
        return Optional.ofNullable(posts.get(id))
                .filter(post -> !post.isRemoved())
                .map(PostDTO::new);
    }

    public PostDTO save(Post post) {
        if (post.getId() == 0) {
            long newId = idCounter.getAndIncrement();
            post.setId(newId);
            posts.put(newId, post);
            return new PostDTO(post);
        } else {
            Post existing = posts.get(post.getId());
            if (existing == null) {
                throw new NotFoundException("Сообщение с id " + post.getId() + " не найдено!");
            }
            if (existing.isRemoved()) {
                throw new NotFoundException("Сообщение с id " + post.getId() + " уже удалено!");
            }
            existing.setContent(post.getContent());
            return new PostDTO(existing);
        }
    }

    public void removeById(long id) {
        if (posts.containsKey(id)) {
            posts.get(id).setRemoved(true);
        } else {
            throw new NotFoundException("Сообщение с id " + id + " не найдено!");
        }
    }
}
