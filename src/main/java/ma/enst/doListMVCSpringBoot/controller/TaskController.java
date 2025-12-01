package ma.enst.doListMVCSpringBoot.controller;

import ma.enst.doListMVCSpringBoot.model.Tasks;
import ma.enst.doListMVCSpringBoot.service.ITaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TaskController {

    private ITaskService taskService;

    @GetMapping("/")
    public String getTask(Model model,@RequestParam(name = "page", defaultValue = "0") int page,@RequestParam(name = "size", defaultValue = "5") int size) {
        System.out.println(page);
        Page<Tasks> allTasks = taskService.fetchTasks(page, size);

        model.addAttribute("allTasks", allTasks.getContent());
        model.addAttribute("pages", allTasks.getTotalPages());
        model.addAttribute("actuelPage", allTasks.getPageable().getPageNumber());
        return "home";
    }


    @PostMapping("/addTask")
    public String ajouterT(@ModelAttribute Tasks tasks, Model model) {
        taskService.ajouterTask(tasks);
//        model.addAttribute("allTasks", taskService.fetchTasks());
        return "redirect:/";
    }

    @RequestMapping("/deleteTask")
    public String deleteTask(int id, Model model) {
        taskService.deleteTask(id);
//        model.addAttribute("allTasks", taskService.fetchTasks());
        return "redirect:/";
    }

    @PostMapping("chercher")
    public String getTask(@RequestParam(name = "name") String nm, Model model) {
        List<Tasks> task = taskService.findTask(nm);
        model.addAttribute("allTasks", task);
        return "home";
    }

    @Autowired
    public void setTaskService(ITaskService taskService) {
        this.taskService = taskService;
    }

}
