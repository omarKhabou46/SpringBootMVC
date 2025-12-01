package ma.enst.doListMVCSpringBoot.service;


import ma.enst.doListMVCSpringBoot.model.Tasks;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ITaskService {
    void ajouterTask(Tasks task);
    void deleteTask(Integer id);
    Page<Tasks> fetchTasks(int page, int size);
    List<Tasks> findTask(String task);
}
