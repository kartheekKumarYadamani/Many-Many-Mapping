package org.belenits.assocciation.manymanymapping.repository;

import org.belenits.assocciation.manymanymapping.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
}
