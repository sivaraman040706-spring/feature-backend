package com.Fita.demosec12pm.Repo;

import com.Fita.demosec12pm.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users,Integer> {

    Users findByUserName (String username);

}
