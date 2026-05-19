package ch.samt.customers.service;

import ch.samt.customers.data.CustomerRepository;
import ch.samt.customers.data.MealGroupRepository;
import ch.samt.customers.domain.Customer;
import ch.samt.customers.domain.MealGroup;
import ch.samt.customers.domain.Reservation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MealGroupService {

    private final MealGroupRepository mealGroupRepository;

    @Autowired
    public MealGroupService(MealGroupRepository mealGroupRepository) {
        this.mealGroupRepository = mealGroupRepository;
    }

    public List<MealGroup> findAll() {
        return mealGroupRepository.findAll();
    }

    public void save(@Valid MealGroup mealGroup) {
        try {
            mealGroupRepository.save(mealGroup);
        } catch (RuntimeException ex) {
            throw new RuntimeException("Errore durante il save del customer in DB: " + mealGroup, ex);
        }
    }
/*
    public List<MealGroup> findBySurnameIgnoreCase(String surnameToFilter) {
        return mealGroupRepository.findBySurnameIgnoreCase(surnameToFilter);
    }

    public List<MealGroup> findByAgeLessThan(Integer integer) {
        return mealGroupRepository.findByAgeLessThan(integer);
    }
*/
    public MealGroup findById(Long customerId) {
        return mealGroupRepository.findById(customerId).orElse(null);
    }
}
