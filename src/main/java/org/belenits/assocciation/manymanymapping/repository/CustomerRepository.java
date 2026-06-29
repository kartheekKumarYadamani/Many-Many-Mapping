package org.belenits.assocciation.manymanymapping.repository;

import org.belenits.assocciation.manymanymapping.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer> {
}
