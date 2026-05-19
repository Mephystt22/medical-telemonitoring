package com.medical.dao;

import com.medical.entity.Alert;
import com.medical.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlertDAO {

    public void add(Alert alert) throws SQLException {
        String sql = "INSERT INTO alert " +
                     "(patient_id, measurement_id, alert_type, severity, message, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        Connection        conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setInt(1, alert.getPatientId());
            stmt.setObject(2, alert.getMeasurementId()); // nullable
            stmt.setString(3, alert.getAlertType());
            stmt.setString(4, alert.getSeverity());
            stmt.setString(5, alert.getMessage());
            stmt.setString(6, "NEW");

            stmt.executeUpdate();

        } finally {
            DBUtil.close(conn, stmt, null);
        }
    }

    // Get all alerts, most recent first
    public List<Alert> getAll() throws SQLException {
        List<Alert> list = new ArrayList<>();
        String sql = "SELECT * FROM alert ORDER BY created_at DESC";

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

    public List<Alert> getByPatient(int patientId) throws SQLException {
        List<Alert> list = new ArrayList<>();
        String sql = "SELECT * FROM alert WHERE patient_id = ? ORDER BY created_at DESC";

        Connection        conn = null;
        PreparedStatement stmt = null;
        ResultSet         rs   = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } finally {
            DBUtil.close(conn, stmt, rs);
        }

        return list;
    }

    // Update alert status (NEW -> ACKNOWLEDGED -> RESOLVED)
    public void updateStatus(int id, String status) throws SQLException {
        String sql = "UPDATE alert SET status = ? WHERE id = ?";

        Connection        conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, status);
            stmt.setInt(2, id);
            stmt.executeUpdate();

        } finally {
            DBUtil.close(conn, stmt, null);
        }
    }

    private Alert mapRow(ResultSet rs) throws SQLException {
        Alert a = new Alert();
        a.setId(rs.getInt("id"));
        a.setPatientId(rs.getInt("patient_id"));
        a.setMeasurementId((Integer) rs.getObject("measurement_id"));
        a.setAlertType(rs.getString("alert_type"));
        a.setSeverity(rs.getString("severity"));
        a.setMessage(rs.getString("message"));
        a.setStatus(rs.getString("status"));

        Timestamp ts = rs.getTimestamp("created_at");
        if (ts != null) {
            a.setCreatedAt(ts.toLocalDateTime());
        }

        return a;
    }
}
