package com.medical.dao;

import com.medical.entity.Doctor;
import com.medical.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    public void add(Doctor doctor) throws SQLException {
        String sql = "INSERT INTO doctor (first_name, last_name, email, specialization) VALUES (?, ?, ?, ?)";

        Connection        conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, doctor.getFirstName());
            stmt.setString(2, doctor.getLastName());
            stmt.setString(3, doctor.getEmail());
            stmt.setString(4, doctor.getSpecialization());

            stmt.executeUpdate();

        } finally {
            DBUtil.close(conn, stmt, null);
        }
    }

    public List<Doctor> getAll() throws SQLException {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM doctor ORDER BY last_name, first_name";

        Connection conn = null;
        Statement  stmt = null;
        ResultSet  rs   = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.createStatement();
            rs   = stmt.executeQuery(sql);

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } finally {
            DBUtil.close(conn, stmt, rs);
        }

        return list;
    }

    public Doctor getById(int id) throws SQLException {
        String sql = "SELECT * FROM doctor WHERE id = ?";

        Connection        conn = null;
        PreparedStatement stmt = null;
        ResultSet         rs   = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

        } finally {
            DBUtil.close(conn, stmt, rs);
        }

        return null;
    }

    public void update(Doctor doctor) throws SQLException {
        String sql = "UPDATE doctor SET first_name=?, last_name=?, email=?, specialization=? WHERE id=?";

        Connection        conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, doctor.getFirstName());
            stmt.setString(2, doctor.getLastName());
            stmt.setString(3, doctor.getEmail());
            stmt.setString(4, doctor.getSpecialization());
            stmt.setInt(5, doctor.getId());

            stmt.executeUpdate();

        } finally {
            DBUtil.close(conn, stmt, null);
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM doctor WHERE id = ?";

        Connection        conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();

        } finally {
            DBUtil.close(conn, stmt, null);
        }
    }

    private Doctor mapRow(ResultSet rs) throws SQLException {
        Doctor d = new Doctor();
        d.setId(rs.getInt("id"));
        d.setFirstName(rs.getString("first_name"));
        d.setLastName(rs.getString("last_name"));
        d.setEmail(rs.getString("email"));
        d.setSpecialization(rs.getString("specialization"));
        return d;
    }
}
