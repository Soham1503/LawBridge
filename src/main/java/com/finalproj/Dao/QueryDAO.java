package com.finalproj.Dao;

import com.finalproj.Model.Query;
import java.sql.*;

public class QueryDAO {
    private Connection conn;

    public QueryDAO(Connection conn) {
        this.conn = conn;
    }

    public void insertQuery(Query query) throws SQLException {
        String sql = "INSERT INTO queries (user, lawyer, content) VALUES (?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, query.getUser());
        stmt.setString(2, query.getLawyer());
        stmt.setString(3, query.getContent());
        stmt.executeUpdate();
    }

    // You can add getQueriesByUser or getAllQueries as needed
}