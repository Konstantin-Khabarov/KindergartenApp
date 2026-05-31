package factory;

import db.DbConnectionFactory;
import repository.JdbcKindergartenRepository;
import repository.KindergartenRepository;

import java.sql.SQLException;

public class RepositoryFactory {
    public static KindergartenRepository create() {
        try {
            return new JdbcKindergartenRepository(DbConnectionFactory.getConnection());
        } catch (SQLException e) {
            throw new RuntimeException("Не удалось подключиться к базе данных", e);
        }
    }
}
