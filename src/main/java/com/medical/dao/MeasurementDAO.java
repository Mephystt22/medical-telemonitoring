package com.medical.dao;

import com.medical.entity.Measurement;
import com.medical.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MeasurementDAO {

    public void add(Measurement m) throws SQLException {
        String sql = "INSERT INTO measurement " +
                     "(patient_id, temperature, heart_rate, blood_pressure, " +
                     "blood_glucose, oxygen_saturation, notes) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection        conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(sql);

            stmt.setInt(1, m.getPatientId());
            // setObject handles null values correctly for wrapper types
            stmt.setObject(2, m.getTemperature());
            stmt.setObject(3, m.getHeartRate());
            stmt.setString(4, m.getBloodPressure());
            stmt.setObject(5, m.getBloodGlucose());
            stmt.setObject(6, m.getOxygenSaturation());
            stmt.setString(7, m.getNotes());

            stmt.executeUpdate();

        } finally {
            DBUtil.close(conn, stmt, null);
        }
    }

    // Get all measurements for a patient, most recent first
    public List<Measurement> getByPatient(int patientId) throws SQLException {
        List<Measurement> list = new ArrayList<>();
        String sql = "SELECT * FROM measurement WHERE patient_id = ? ORDER BY measured_at DESC";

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

    // Get only the most recent measurement for a patient
    public Measurement getLatestByPatient(int patientId) throws SQLException {
        String sql = "SELECT * FROM measurement WHERE patient_id = ? ORDER BY measured_at DESC LIMIT 1";

        Connection        conn = null;
        PreparedStatement stmt = null;
        ResultSet         rs   = null;

        try {
            conn = DBUtil.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, patientId);
            rs = stmt.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

        } finally {
            DBUtil.close(conn, stmt, rs);
        }

        return null;
    }

    public List<Measurement> getAll() throws SQLException {
        List<Measurement> list = new ArrayList<>();
        String sql = "SELECT * FROM measurement ORDER BY measured_at DESC";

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

    private Measurement mapRow(ResultSet rs) throws SQLException {
        Measurement m = new Measurement();
        m.setId(rs.getInt("id"));
        m.setPatientId(rs.getInt("patient_id"));

        // getObject returns null if column is NULL - correct for wrapper types
        m.setTemperature((Double)  rs.getObject("temperature"));
        m.setHeartRate((Integer)   rs.getObject("heart_rate"));
        m.setBloodPressure(        rs.getString("blood_pressure"));
        m.setBloodGlucose((Double) rs.getObject("blood_glucose"));
        m.setOxygenSaturation((Double) rs.getObject("oxygen_saturation"));
        m.setNotes(rs.getString("notes"));

        Timestamp ts = rs.getTimestamp("measured_at");
        if (ts != null) {
            m.setMeasuredAt(ts.toLocalDateTime());
        }

        return m;
    }
}
