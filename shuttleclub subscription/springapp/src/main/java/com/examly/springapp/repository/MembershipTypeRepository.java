package com.examly.springapp.repository;






import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import com.examly.springapp.model.MembershipType;
@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType,Long>{

   
                List<MembershipType>findByTypeNameContainingIgnoreCase(String name);
                @Query("SELECT m FROM MembershipType m WHERE m.price BETWEEN :min AND :max")
                List<MembershipType> findByPriceRange(@Param("min") double min,@Param("max") double max);

                @Query("SELECT m FROM MembershipType m WHERE m.durationInMonths >:duration")
                List<MembershipType> findByDurationGreaterThan(@Param("duration") int duration);

                @Query("SELECT m FROM MembershipType m WHERE m.price < :price")
                List<MembershipType> findByPriceLessThan(@Param("price") double price);
    
}
