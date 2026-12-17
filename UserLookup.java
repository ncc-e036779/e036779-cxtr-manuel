package com.checkmarx.demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public final class UserLookup {
      private final Connection database;

    public UserLookup(Connection database) {
              this.database = database;
    }

    public ResultSet lookup(String userId) throws SQLException {
              PreparedStatement query =
                                database.prepareStatement("SELECT username FROM users WHERE id = ?");
              query.setString(1, userId);
              return query.executeQuery();
    }
}
