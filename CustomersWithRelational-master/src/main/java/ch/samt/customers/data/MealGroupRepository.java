package ch.samt.customers.data;

import ch.samt.customers.domain.Customer;
import ch.samt.customers.domain.MealGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MealGroupRepository extends JpaRepository<MealGroup, Long> {
/*
    List<MealGroup> findBySurnameIgnoreCase(String surname);

    List<MealGroup> findByAgeLessThan(Integer agelimit);*/
}
