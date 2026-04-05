package projects;

import java.util.List;
import java.util.Scanner;

import projects.entity.Project;
import projects.exception.DbException;
import projects.service.ProjectService;

public class ProjectsApp {

    private Scanner scanner = new Scanner(System.in);
    private ProjectService projectService = new ProjectService();
    private Project curProject;

    public static void main(String[] args) {
        new ProjectsApp().processUserSelections();
    }

    private void processUserSelections() {
        boolean done = false;

        while (!done) {
            try {
                printMenu();
                Integer selection = getIntInput("Enter a menu selection");

                switch (selection) {
                    case 1:
                        listProjects();
                        break;
                    case 2:
                        selectProject();
                        break;
                    case 3:
                        showCurrentProject();
                        break;
                    case 4:
                        updateProjectDetails();
                        break;
                    case 5:
                        deleteProject();
                        break;
                    case 6:
                        done = true;
                        System.out.println("\nGoodbye!");
                        break;
                    default:
                        System.out.println("\nPlease enter a valid number.");
                }
            } catch (DbException e) {
                System.out.println("\nError: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\nUnexpected error: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println("\nMenu");
        System.out.println("1) List projects");
        System.out.println("2) Select a project");
        System.out.println("3) Show current project");
        System.out.println("4) Update project details");
        System.out.println("5) Delete a project");
        System.out.println("6) Exit");
    }

    private void listProjects() {
        List<Project> projects = projectService.fetchProjects();

        System.out.println("\nProjects:");
        for (Project project : projects) {
            System.out.println(project.getProjectId() + ": " + project.getProjectName());
        }
    }

    private void selectProject() {
        listProjects();

        Integer projectId = getIntInput("\nEnter project ID to select");
        curProject = projectService.fetchProjectById(projectId);

        System.out.println("\nSelected project:");
        printProject(curProject);
    }

    private void showCurrentProject() {
        if (curProject == null) {
            System.out.println("\nPlease select a project.");
            return;
        }

        System.out.println("\nCurrent project:");
        printProject(curProject);
    }

    private void updateProjectDetails() {
        if (curProject == null) {
            System.out.println("\nPlease select a project.");
            return;
        }

        System.out.println("\nLeave a field blank to keep the current value.");

        String projectName = getStringInput(
                "Project name [" + curProject.getProjectName() + "]");
        String estimatedHours = getStringInput(
                "Estimated hours [" + curProject.getEstimatedHours() + "]");
        String actualHours = getStringInput(
                "Actual hours [" + curProject.getActualHours() + "]");
        String difficulty = getStringInput(
                "Difficulty [" + curProject.getDifficulty() + "]");
        String notes = getStringInput(
                "Notes [" + curProject.getNotes() + "]");

        Project project = new Project();

        project.setProjectId(curProject.getProjectId());
        project.setProjectName(projectName.isBlank() ? curProject.getProjectName() : projectName);
        project.setEstimatedHours(estimatedHours.isBlank()
                ? curProject.getEstimatedHours()
                : Double.parseDouble(estimatedHours));
        project.setActualHours(actualHours.isBlank()
                ? curProject.getActualHours()
                : Double.parseDouble(actualHours));
        project.setDifficulty(difficulty.isBlank()
                ? curProject.getDifficulty()
                : Integer.parseInt(difficulty));
        project.setNotes(notes.isBlank() ? curProject.getNotes() : notes);

        projectService.modifyProjectDetails(project);
        curProject = projectService.fetchProjectById(curProject.getProjectId());

        System.out.println("\nProject successfully updated.");
        printProject(curProject);
    }

    private void deleteProject() {
        listProjects();

        Integer projectId = getIntInput("\nEnter project ID to delete");
        projectService.deleteProject(projectId);

        System.out.println("\nProject with ID " + projectId + " was deleted.");

        if (curProject != null && curProject.getProjectId().equals(projectId)) {
            curProject = null;
        }
    }

    private void printProject(Project project) {
        System.out.println("Project ID: " + project.getProjectId());
        System.out.println("Project Name: " + project.getProjectName());
        System.out.println("Estimated Hours: " + project.getEstimatedHours());
        System.out.println("Actual Hours: " + project.getActualHours());
        System.out.println("Difficulty: " + project.getDifficulty());
        System.out.println("Notes: " + project.getNotes());
    }

    private Integer getIntInput(String prompt) {
        System.out.print(prompt + ": ");
        String input = scanner.nextLine().trim();
        return Integer.valueOf(input);
    }

    private String getStringInput(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim();
    }
}