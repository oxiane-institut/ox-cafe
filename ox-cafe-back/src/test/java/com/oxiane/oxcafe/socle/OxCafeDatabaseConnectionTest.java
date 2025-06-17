/*
 *  Copyright 2025 OXiane Institut
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package com.oxiane.oxcafe.socle;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

@SpringBootTest
public class OxCafeDatabaseConnectionTest {

    @Autowired
    private DataSource dataSource;

    @Test
    void shouldConnectToOxCafeDatabase() throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            var meta = connection.getMetaData();

            String dbUrl = meta.getURL();
            String dbProductName = meta.getDatabaseProductName();
            String dbDriverName = meta.getDriverName();
            String dbDatabaseVersion = meta.getDatabaseProductVersion();
            String currentDbName = null;

            try (Statement stmt = connection.createStatement()) {
                ResultSet rs = stmt.executeQuery("SELECT current_database()");
                if (rs.next()) {
                    currentDbName = rs.getString(1);
                }
            }

            System.out.println("✅ Connected to DB: " + currentDbName + " via " + dbProductName + " (" + dbUrl + ")");
            System.out.println("✅ Driver: " + dbDriverName);
            System.out.println("✅ DB Version: " + dbDatabaseVersion);

            Assertions.assertThat(currentDbName).isEqualTo("ox-cafe-db");
            Assertions.assertThat(dbProductName.toLowerCase()).contains("postgresql");
        }
    }
}
