package com.danil.labs.repository;

import com.danil.labs.entity.DepartmentEntity;
import com.danil.labs.exception.RepositoryException;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JdbcDepartmentRepo implements DepartmentRepository {
    private final DataSource dataSource;
    private static final Logger log = LoggerFactory.getLogger(JdbcDepartmentRepo.class);

    public JdbcDepartmentRepo(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public int save(DepartmentEntity entity) {
        String sql = """
                INSERT INTO department (name, budget)
                VALUES (?, ?)
                RETURNING id
                """;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, entity.getName());
            statement.setObject(2, entity.isBudget(), Types.BOOLEAN);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt("id");
                }
                throw new SQLException("INSERT не вернул id");
            }
        } catch (SQLException e) {
            log.error("Не удалось сохранить подразделение", e);
            throw new RepositoryException("Не удалось сохранить подразделение", e);
        }
    }

    @Override
    public DepartmentEntity findById(int id) {
        String sql = " SELECT id, name, budget FROM department WHERE id = ? ";

        try (Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
              if (resultSet.next()) {
                  return new DepartmentEntity(
                          resultSet.getInt("id"),
                          resultSet.getString("name"),
                          resultSet.getObject("budget", Boolean.class)
                  );
              }
              return null;
            }
        } catch (SQLException e) {
            log.error("не удалось найти подразделение по id: {}", id, e);
            throw new RepositoryException("Не удалось найти подразделение о id: " + id, e);
        }
    }

    @Override
    public DepartmentEntity findByField(String name) {
        String sql = "SELECT id, name, budget FROM department WHERE name = ?";

        try (Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new DepartmentEntity(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getObject("budget", Boolean.class)
                    );
                }
                return null;
            }
        } catch (SQLException e) {
            log.error("Не удолось найти подразделение по имени {}", name, e);
            throw new RepositoryException("Не удалось найти подразделение по имени: " + name, e);
        }
    }

    @Override
    public List<DepartmentEntity> findAll() {
        String sql = "SELECT id, name, budget FROM department ORDER BY id";
        List<DepartmentEntity> departments = new ArrayList<>();

        try (Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    departments.add(new DepartmentEntity(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getObject("budget", Boolean.class)
                    ));
                }
            return departments;
        } catch (SQLException e) {
            log.error("Не удалось получить список подразделений", e);
            throw new RepositoryException("Не удалось получить список подразделений", e);
        }
    }

    @Override
    public boolean update(DepartmentEntity entity) {
        if (entity.getId() == null) {
            return false;
        }

        String sql = """
                UPDATE department
                SET name = ?, budget = ?
                WHERE id = ?
                """;
        try (Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, entity.getName());
            statement.setObject(2, entity.isBudget(), Types.BOOLEAN);
            statement.setInt(3, entity.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            log.error("Не удалось обновить подразделение с id {}", entity.getId(), e);
            throw new RepositoryException("Не удалось обновить подразделение с id: " + entity.getId(), e);
        }
    }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM department WHERE id = ?";
        try (Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            log.error("Не удалось удалить подразделение с id {}", id, e);
            throw new RepositoryException("Не удалось удалить подразделение с id: " + id, e);
        }
    }
}
