package com.javatechie.repository;

import com.javatechie.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author user
 */
public interface ItemRepository extends JpaRepository<Item, Integer> {
    
}
