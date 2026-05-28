package com.javatechie.repository;

import com.javatechie.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author user
 */
public interface AccountRepository extends JpaRepository<Account, Integer> {
    
}
