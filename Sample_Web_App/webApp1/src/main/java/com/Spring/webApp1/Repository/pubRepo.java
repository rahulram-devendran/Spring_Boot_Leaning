package com.Spring.webApp1.Repository;

import com.Spring.webApp1.Entity.Publisher;
import org.springframework.data.repository.CrudRepository;

public interface pubRepo extends CrudRepository<Publisher,Long> {
}
