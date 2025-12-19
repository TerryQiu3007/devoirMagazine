package sio.devoir2magazine.repositories;

import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.entities.Article;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Integer>
{
    @Override
    <S extends Article> List<S> findAll(Example<S> example);
}
