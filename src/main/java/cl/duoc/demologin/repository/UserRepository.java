package cl.duoc.demologin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.demologin.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{

}
