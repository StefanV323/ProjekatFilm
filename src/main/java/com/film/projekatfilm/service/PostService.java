package com.film.projekatfilm.service;

import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.entity.Post;
import com.film.projekatfilm.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public List<Post> getAllPosts() {
        return postRepository.findByAktivan(Post.AKTIVAN);
    }

    public Post getPostById(Integer postId) {
        return postRepository.findById(postId).orElse(null);
    }

    public void savePost(Post post) {
        postRepository.save(post);
    }

    public List<Post> getPostsByKorisnik(Korisnik korisnik) {
        return postRepository.findByKorisnik(korisnik);
    }

    public long countPostByKorisnik(Korisnik korisnik) {
        return postRepository.countByKorisnikAndAktivan(korisnik, Post.AKTIVAN);
    }

    public void deletePostKorisnik(Integer postId) {
        Post post = postRepository.findById(postId).orElse(null);

        if (post != null) {
            post.obrisi();
            postRepository.save(post);
        }
    }

    public void reportPost(Integer postId) {

        Post post = postRepository.findById(postId).orElse(null);

        if (post != null && post.getAktivan() == Post.AKTIVAN) {
            post.setBrojPrijava(post.getBrojPrijava() + 1);
            postRepository.save(post);
        }

    }

}
