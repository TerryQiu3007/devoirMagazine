package sio.devoir2magazine.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.entities.Pigiste;

@Repository
public interface PigisteRepository extends JpaRepository<Pigiste, Integer>
{

}
