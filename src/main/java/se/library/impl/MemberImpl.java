package se.library.impl;

import se.library.model.Member;
import se.library.dao.MemberDAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberImpl implements MemberDAO {

    private final String url;
    private final String user;
    private final String password;

    //  för anslutningsinställningar
    public MemberImpl(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    //  för databasanslutning
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    @Override
    public Member create(Member member) {
        String sql = "INSERT INTO Member (name, address, email, mobile) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, member.getName());
            pstmt.setString(2, member.getAddress());
            pstmt.setString(3, member.getEmail());
            pstmt.setString(4, member.getMobile());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        int generatedId = rs.getInt(1);
                        member.setId(generatedId);
                        return member;
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Fel vid create: " + e.getMessage());
        }

        return null;
    }

    @Override
    public Member findById(int id) {
        String sql = "SELECT id, name, address, email, mobile FROM Member WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Namn: " + rs.getString("name"));
                    System.out.println("Adress: " + rs.getString("address"));
                    System.out.println("E-post: " + rs.getString("email"));
                    System.out.println("Mobil: " + rs.getString("mobile"));

                    return new Member(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("address"),
                            rs.getString("email"),
                            rs.getString("mobile")
                    );
                } else {
                    System.out.println("⚠️ Det finns ingen medlem med ID: " + id);
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Fel vid findById: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Member member, int id) {
        String sql = "UPDATE Member SET name = ?, address = ?, email = ?, mobile = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, member.getName());
            pstmt.setString(2, member.getAddress());
            pstmt.setString(3, member.getEmail());
            pstmt.setString(4, member.getMobile());
            pstmt.setInt(5, id);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Fel vid update: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM Member WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Fel vid delete: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Member> findAll() {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT id, name, address, email, mobile FROM Member ORDER BY id";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("%-5s %-20s %-25s %-25s %-15s%n", "ID", "Namn", "Adress", "E-post", "Mobil");
            System.out.println("──────────────────────────────────────────────────────");

            while (rs.next()) {
                Member member = new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("email"),
                        rs.getString("mobile")
                );
                members.add(member);

                System.out.printf("%-5d %-20s %-25s %-25s %-15s%n",
                        member.getId(),
                        member.getName(),
                        member.getAddress(),
                        member.getEmail(),
                        member.getMobile()
                );
            }

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("Antal medlemmar: %d%n", members.size());

        } catch (SQLException e) {
            System.err.println("❌ Fel vid findAll: " + e.getMessage());
        }

        return members;
    }

    @Override
    public List<Member> findByName(String name) {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT id, name, address, email, mobile FROM Member WHERE name LIKE ? ORDER BY id";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + name + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Member member = new Member(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("address"),
                            rs.getString("email"),
                            rs.getString("mobile")
                    );
                    members.add(member);
                }
            }

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("%-5s %-20s %-25s %-25s %-15s%n", "ID", "Namn", "Adress", "E-post", "Mobil");
            System.out.println("──────────────────────────────────────────────────────");

            for (Member member : members) {
                System.out.printf("%-5d %-20s %-25s %-25s %-15s%n",
                        member.getId(),
                        member.getName(),
                        member.getAddress(),
                        member.getEmail(),
                        member.getMobile()
                );
            }

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("Antal medlemmar som matchar '%s': %d%n", name, members.size());

        } catch (SQLException e) {
            System.err.println("❌ Fel vid findByName: " + e.getMessage());
        }

        return members;
    }
}
