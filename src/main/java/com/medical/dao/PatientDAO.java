package com.medical.dao;

import com.medical.entity.Patient;
import com.medical.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {

    // INSERT a new patient into the database
    public void add(Patient patient) throws SQLException {
        String sql = "INSERT INTO patient (first_name, last_name, email, phone) VALUES (?, ?, ?, ?)";

        Connection        conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, patient.getFirstName());
            stmt.setString(2, patient.getLastName());
            stmt.setString(3, patient.getEmail());
            stmt.setString(4, patient.getPhone());

            stmt.executeUpdate();

        } finally {
            DBUtil.close(conn, stmt, null);
        }
    }

    // SELECT all patients ordered by name
    public List<Patient> getAll() throws SQLException {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM patient ORDER BY last_name, first_name";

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

    // SELECT one patient by ID
    public Patient getById(int id) throws SQLException {
        String sql = "SELECT * FROM patient WHERE id = ?";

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

        return null; // Not found
    }

    // UPDATE existing patient
    public void update(Patient patient) throws SQLException {
        String sql = "UPDATE patient SET first_name=?, last_name=?, email=?, phone=? WHERE id=?";

        Connection        conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, patient.getFirstName());
            stmt.setString(2, patient.getLastName());
            stmt.setString(3, patient.getEmail());
            stmt.setString(4, patient.getPhone());
            stmt.setInt(5, patient.getId());

            stmt.executeUpdate();

        } finally {
            DBUtil.close(conn, stmt, null);
        }
    }

    // DELETE patient by ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM patient WHERE id = ?";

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

    // Map one ResultSet row into a Patient object
    private Patient mapRow(ResultSet rs) throws SQLException {
        Patient p = new Patient();
        p.setId(rs.getInt("id"));
        p.setFirstName(rs.getString("first_name"));
        p.setLastName(rs.getString("last_name"));
        p.setEmail(rs.getString("email"));
        p.setPhone(rs.getString("phone"));
        return p;
    }
}
