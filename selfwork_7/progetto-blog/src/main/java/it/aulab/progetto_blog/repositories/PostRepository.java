package it.aulab.progetto_blog.repositories;

//import java.util.List;

import org.springframework.data.repository.CrudRepository;

import it.aulab.progetto_blog.models.Post;


public interface PostRepository extends CrudRepository<Post, Long> {

    //List<Post>

}
