package projects.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import projects.db.DbConnection;
import projects.entity.Project;
import projects.exception.DbException;

public class ProjectDao {

    public List<Project> fetchProjects() {
        String sql = "SELECT project_id, project_name, estimated_hours, actual_hours, difficulty, notes "
                + "FROM project ORDER BY project_id";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            List<Project> projects = new ArrayList<>();

            while (rs.next()) {
                Project project = new Project();

                project.setProjectId(rs.getInt("project_id"));
                project.setProjectName(rs.getString("project_name"));
                project.setEstimatedHours(rs.getDouble("estimated_hours"));
                project.setActualHours(rs.getDouble("actual_hours"));
                project.setDifficulty(rs.getInt("difficulty"));
                project.setNotes(rs.getString("notes"));

                projects.add(project);
            }

            return projects;

        } catch (SQLException e) {
            throw new DbException("Error fetching projects", e);
        }
    }

    public Project fetchProjectById(int projectId) {
        String sql = "SELECT project_id, project_name, estimated_hours, actual_hours, difficulty, notes "
                + "FROM project WHERE project_id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, projectId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Project project = new Project();

                    project.setProjectId(rs.getInt("project_id"));
                    project.setProjectName(rs.getString("project_name"));
                    project.setEstimatedHours(rs.getDouble("estimated_hours"));
                    project.setActualHours(rs.getDouble("actual_hours"));
                    project.setDifficulty(rs.getInt("difficulty"));
                    project.setNotes(rs.getString("notes"));

                    return project;
                }

                return null;
            }

        } catch (SQLException e) {
            throw new DbException("Error fetching project", e);
        }
    }

    public boolean modifyProjectDetails(Project project) {
        String sql = ""
                + "UPDATE project SET "
                + "project_name = ?, "
                + "estimated_hours = ?, "
                + "actual_hours = ?, "
                + "difficulty = ?, "
                + "notes = ? "
                + "WHERE project_id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            stmt.setString(1, project.getProjectName());
            stmt.setDouble(2, project.getEstimatedHours());
            stmt.setDouble(3, project.getActualHours());
            stmt.setInt(4, project.getDifficulty());
            stmt.setString(5, project.getNotes());
            stmt.setInt(6, project.getProjectId());

            int rowsAffected = stmt.executeUpdate();

            conn.commit();

            return rowsAffected == 1;

        } catch (SQLException e) {
            throw new DbException("Error updating project", e);
        }
    }

    public boolean deleteProject(int projectId) {
        String sql = "DELETE FROM project WHERE project_id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            stmt.setInt(1, projectId);

            int rowsAffected = stmt.executeUpdate();

            conn.commit();

            return rowsAffected == 1;

        } catch (SQLException e) {
            throw new DbException("Error deleting project", e);
        }
    }
}