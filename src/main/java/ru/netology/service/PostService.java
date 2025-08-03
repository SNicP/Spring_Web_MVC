package ru.netology.service;

import org.springframework.stereotype.Service;
import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;
import ru.netology.model.PostDTO;
import ru.netology.repository.PostRepositoryStubImpl;
import java.util.List;

@Service
public class PostService {
    private final PostRepositoryStubImpl repository;

    public PostService(PostRepositoryStubImpl repository) {
        this.repository = repository;
    }

    public List<PostDTO> all() {
        return repository.all();
    }

    public List<Post> allService() {
        return repository.allService();
    }

    public PostDTO getById(long id) {
        return repository.getById(id).orElseThrow(NotFoundException::new);
    }

    public PostDTO save(Post post) {
        return repository.save(post);
    }

    public void removeById(long id) {
        repository.removeById(id);
    }
}
