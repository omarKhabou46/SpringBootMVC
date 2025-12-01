package ma.enst.doListMVCSpringBoot.dao;

import ma.enst.doListMVCSpringBoot.model.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;


public interface TaskRepository extends JpaRepository<Tasks, Integer> {
    List<Tasks> findTasksByName(String task);
}
