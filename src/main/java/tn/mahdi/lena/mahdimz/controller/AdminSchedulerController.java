package tn.mahdi.lena.mahdimz.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.mahdi.lena.mahdimz.services.ScheduledTasksService;

@RestController
@RequestMapping("/admin/run-schedule")
public class AdminSchedulerController {

    private final ScheduledTasksService scheduledTasksService;

    public AdminSchedulerController(ScheduledTasksService scheduledTasksService) {
        this.scheduledTasksService = scheduledTasksService;
    }

    @GetMapping("/commandes")
    public ResponseEntity<String> runCommandesSchedule() {
        scheduledTasksService.runFindCurrentYearCommandesOrderByNote();
        return ResponseEntity.ok("findCurrentYearCommandesOrderByNote executed");
    }

    @GetMapping("/menu-plus")
    public ResponseEntity<String> runMenuPlusSchedule() {
        scheduledTasksService.runMenuPlusCommande();
        return ResponseEntity.ok("menuPlusCommande executed");
    }
}
