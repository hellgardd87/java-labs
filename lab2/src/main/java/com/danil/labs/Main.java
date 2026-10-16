package com.danil.labs;

import com.danil.labs.config.DatabaseConfig;
import com.danil.labs.config.DatabaseMigration;
import com.danil.labs.entity.DepartmentEntity;
import com.danil.labs.repository.DepartmentRepository;
import com.danil.labs.repository.JdbcDepartmentRepo;
import com.zaxxer.hikari.HikariDataSource;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void rmAllDepartments(DepartmentRepository repo) {
        List<DepartmentEntity> departments = repo.findAll();
        for (DepartmentEntity item : departments) {
            repo.deleteById(item.getId());
        }
    }
    public static void main(String[] args) {
        try (HikariDataSource dataSource = DatabaseConfig.createDataSource()) {
            DatabaseMigration.migrate(dataSource);
            DepartmentRepository repository = new JdbcDepartmentRepo(dataSource);

            // save
            int id = repository.save(new DepartmentEntity(null, "Тестирование", true));
            log.info("Запись сохранена с id: {}", id);

            //findByID
            DepartmentEntity department = repository.findById(id);
            log.info("Найдено по id: {}", department.getName());

            //findByField
            DepartmentEntity found = repository.findByField("Тестирование");
            log.info("Найдено по name: {}", found.getId());

            //update
            department.setName("Отдел тестирования");
            department.setBudget(false);
            log.info("Обновлено: {}", repository.update(department));

            // findAll
            for (DepartmentEntity item : repository.findAll()) {
                log.info("id = {}, name = {}, budget = {}", item.getId(), item.getName(), item.isBudget());
            }

            //delete
            repository.deleteById(id);
            log.info("После удаления: {}", repository.findById(id));

            repository.deleteById(id);
            log.info("Повторное удаление");
            log.info("Обновление удаленной записи: {}", repository.update(department));
        }
    }

}
