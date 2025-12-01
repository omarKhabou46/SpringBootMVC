package ma.enst.doListMVCSpringBoot.service;

import lombok.AllArgsConstructor;
import ma.enst.doListMVCSpringBoot.dao.TaskRepository;
import ma.enst.doListMVCSpringBoot.model.Tasks;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TaskService implements ITaskService{

    private TaskRepository taskRepository;

    @Override
    public void ajouterTask(Tasks task) {
        taskRepository.save(task);
    }

    @Override
    public void deleteTask(Integer id) {
        taskRepository.deleteById(id);
    }

    @Override
    public Page<Tasks> fetchTasks(int page, int size) {
        Page<Tasks> tasksPage = taskRepository.findAll(PageRequest.of(page, size));
        return tasksPage;
    }

    @Override
    public List<Tasks> findTask(String task) {
        return taskRepository.findTasksByName(task);
    }

}
