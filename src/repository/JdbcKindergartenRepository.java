package repository;

import model.Child;
import model.Group;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcKindergartenRepository implements KindergartenRepository {
    private final Connection connection;

    public JdbcKindergartenRepository(Connection connection) {
        this.connection = connection;
    }

    // ── Repository<Group, String> ──────────────────────────────────────────

    @Override
    public void add(Group group) {
        String sql = "INSERT INTO groups(number, name) VALUES(?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, group.getNumber());
            ps.setString(2, group.getName());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean remove(String groupNumber) {
        String sql = "DELETE FROM groups WHERE number = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, groupNumber);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Group findById(String groupNumber) {
        String sql = "SELECT number, name FROM groups WHERE number = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, groupNumber);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return null;
            Group group = new Group(rs.getString("name"), rs.getString("number"));
            loadChildren(group);
            return group;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Group> findAll() {
        String sql = "SELECT number, name FROM groups ORDER BY number";
        List<Group> groups = new ArrayList<>();
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Group group = new Group(rs.getString("name"), rs.getString("number"));
                loadChildren(group);
                groups.add(group);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return groups;
    }

    @Override
    public boolean exists(String groupNumber) {
        String sql = "SELECT 1 FROM groups WHERE number = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, groupNumber);
            return ps.executeQuery().next();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ── KindergartenRepository ─────────────────────────────────────────────

    @Override
    public int nextChildId() {
        String sql = "SELECT nextval('child_id_seq')";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            rs.next();
            return rs.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void addChild(String groupNumber, Child child) {
        String sql = "INSERT INTO children(id, full_name, gender, age, group_number) VALUES(?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, child.getId());
            ps.setString(2, child.getFullName());
            ps.setString(3, child.getGender());
            ps.setInt(4, child.getAge());
            ps.setString(5, groupNumber);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean removeChild(String groupNumber, int childId) {
        String sql = "DELETE FROM children WHERE id = ? AND group_number = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, childId);
            ps.setString(2, groupNumber);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateChild(String groupNumber, Child child) {
        String sql = "UPDATE children SET full_name = ?, gender = ?, age = ? WHERE id = ? AND group_number = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, child.getFullName());
            ps.setString(2, child.getGender());
            ps.setInt(3, child.getAge());
            ps.setInt(4, child.getId());
            ps.setString(5, groupNumber);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateGroup(String originalNumber, Group group) {
        String sql = "UPDATE groups SET name = ?, number = ? WHERE number = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, group.getName());
            ps.setString(2, group.getNumber());
            ps.setString(3, originalNumber);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ── helpers ────────────────────────────────────────────────────────────

    private void loadChildren(Group group) throws SQLException {
        String sql = "SELECT id, full_name, gender, age FROM children WHERE group_number = ? ORDER BY id";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, group.getNumber());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                group.addChild(new Child(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("gender"),
                        rs.getInt("age")
                ));
            }
        }
    }
}
