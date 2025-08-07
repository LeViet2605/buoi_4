package com.example.demo_1.Responsitory;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.example.demo_1.Model.Task;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Integer> {

    @Query("""
            SELECT t FROM Task t
            WHERE t.requirementName = :requirementName
           """)
    Task getByRequirementName(String requirementName);
}