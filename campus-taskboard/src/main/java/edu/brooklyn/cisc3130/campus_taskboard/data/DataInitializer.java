package edu.brooklyn.cisc3130.campus_taskboard.data;

import edu.brooklyn.cisc3130.campus_taskboard.model.Task;
import edu.brooklyn.cisc3130.campus_taskboard.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final TaskRepository taskRepository;

    public DataInitializer(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public void run(String... args) {
        if (taskRepository.count() == 0) {
            taskRepository.save(new Task(
                    null, "Complete Homework 6",
                    "Finish Spring Data JPA assignment",
                    false, Task.Priority.HIGH, null, null, false));

            taskRepository.save(new Task(
                    null, "Study for Midterm",
                    "Review chapters 1-5",
                    false, Task.Priority.HIGH, null, null, false));

            taskRepository.save(new Task(
                    null, "Buy groceries",
                    "Milk, eggs, bread",
                    true, Task.Priority.LOW, null, null, false));
            taskRepository.save(new Task(
                    null, "Create spotify playlist",
                    "Browse songs",
                    false, Task.Priority.LOW, null, null, false));
            taskRepository.save(new Task(
                    null, "Clean the house",
                    "Vaccuum dust",
                    false, Task.Priority.MEDIUM, null, null, false));
            taskRepository.save(new Task(
                    null, "Create art",
                    "Draw fanart",
                    false, Task.Priority.LOW, null, null, false));
            taskRepository.save(new Task(
                    null, "Make breakfast",
                    "Eggs, pancake",
                    true, Task.Priority.HIGH, null, null, false));
            taskRepository.save(new Task(
                    null, "Make lunch",
                    "Ramen",
                    true, Task.Priority.HIGH, null, null, false));
            taskRepository.save(new Task(
                    null, "Make dinner",
                    "Rice",
                    false, Task.Priority.HIGH, null, null, false));
            taskRepository.save(new Task(
                    null, "Exercise",
                    "Go to the gym",
                    false, Task.Priority.LOW, null, null, false));
        }
    }
}