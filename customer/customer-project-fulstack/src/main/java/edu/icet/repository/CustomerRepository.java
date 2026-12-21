package edu.icet.repository;

import edu.icet.entity.CustomerEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface CustomerRepository extends CrudRepository<CustomerEntity, Integer>{
    List<CustomerEntity> findByName(String name);
}
