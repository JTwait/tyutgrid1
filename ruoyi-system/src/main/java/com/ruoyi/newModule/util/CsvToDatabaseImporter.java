package com.ruoyi.newModule.util;



import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.Reader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class CsvToDatabaseImporter {
    public static void main(String[] args) {
//        String jdbcUrl = "jdbc:mysql://localhost:3306/ry-vue";
//        String username = "root";
//        String password = "root";
//
//        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
//             Reader reader = new FileReader("F:\\project\\Time-Series-Library-noData\\results_Scenario_5.csv");
//             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {
//
//            String sql = "INSERT INTO module_optimize_scheduling (`Time`, `Load`, grid, wind, pv, battery) " +
//                    "VALUES (?, ?, ?, ?, ?, ?)";
//            PreparedStatement statement = connection.prepareStatement(sql);
//
//            for (CSVRecord csvRecord : csvParser) {
//                statement.setString(1, csvRecord.get(0));
//                statement.setString(2, csvRecord.get(1));
//                statement.setString(3, csvRecord.get(2));
//                statement.setString(4, csvRecord.get(3));
//                statement.setString(5, csvRecord.get(4));
//                statement.setString(6, csvRecord.get(5));
//                statement.setString(7, csvRecord.get(6));
//                statement.setString(8, csvRecord.get(7));
//                statement.setString(9, csvRecord.get(8));
//                statement.setString(10, csvRecord.get(9));
//                statement.setString(11, csvRecord.get(10));
//                statement.setString(12, csvRecord.get(11));
//                statement.setString(13, csvRecord.get(12));
//                statement.setString(14, csvRecord.get(13));
//                statement.setString(15, csvRecord.get(14));
//                statement.setString(16, csvRecord.get(15));
//                statement.setString(17, csvRecord.get(16));
//                statement.setString(18, csvRecord.get(17));
//                statement.setString(19, csvRecord.get(18));
//                statement.setString(20, csvRecord.get(19));
//                statement.setString(21, csvRecord.get(20));
//                statement.setString(22, csvRecord.get(21));


//                statement.setString(3, csvRecord.get("column3"));
//                statement.executeUpdate();
//            }
//
//            System.out.println("Data imported successfully!");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }


        String jdbcUrl = "jdbc:mysql://localhost:3306/ry-vue";
        String username = "root";
        String password = "root";
        //先查看表格中有无数据
        //有数据：删除
//        try {
//            // 加载并注册JDBC驱动
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            // 建立数据库连接
//            Connection conn = DriverManager.getConnection(jdbcUrl, username, password);
//
//            // 创建Statement对象来执行SQL语句
//            Statement stmt = conn.createStatement();

            // 删除表
//            String dropTableSQL = "DROP TABLE IF EXISTS module_optimize_scheduling";
//            stmt.executeUpdate(dropTableSQL);

            // 创建新表
//            String createTableSQL = "CREATE TABLE module_optimize_scheduling (" +
//                    "id INT PRIMARY KEY AUTO_INCREMENT, " +
//                    "`time` DOUBLE, `load` DOUBLE, grid DOUBLE, wind DOUBLE, pv DOUBLE, battery DOUBLE)";
//            stmt.executeUpdate(createTableSQL);
//
//            // 关闭Statement和Connection
//            stmt.close();
//            conn.close();
//
//            System.out.println("Table dropped and re-created successfully.");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
        //无数据：从csv文件中导入
        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
             Reader reader = new FileReader("F:\\Users\\lenovo\\Desktop\\rye_data(1).csv");
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {

            String sql = "INSERT INTO rye_data (time, pv_production, wind_production, consumption, spot_market_price, precip_1h, precip_type_idx, prob_precip_1h, clear_sky_rad_W, clear_sky_energy_1h_J, diffuse_rad_W, diffuse_rad_1h_Wh, direct_rad_W, direct_rad_1h_Wh, global_rad_W, global_rad_1h_Wh, sunshine_duration_1h_min, sun_azimuth_d, sun_elevation_d, low_cloud_cover_p, medium_cloud_cover_p, high_cloud_cover_p, total_cloud_cover_p, effective_cloud_cover_p, temp, relative_humidity_2m_p, dew_point_2m_C, wind_speed_2m_ms, wind_dir_2m_d, t_10m_C, relative_humidity_10m_p, dew_point_10m_C, wind_speed_10m_ms, wind_dir_10m_d, t_50m_C, relative_humidity_50m_p, dew_point_50m_C, wind_speed_50m_ms, wind_dir_50m_d, t_100m_C, relative_humidity_100m_p, dew_point_100m_C, wind_speed_100m_ms, wind_dir_100m_d) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);

            for (CSVRecord csvRecord : csvParser) {
                statement.setString(1, csvRecord.get(0));
                statement.setString(2, csvRecord.get(1));
                statement.setString(3, csvRecord.get(2));
                statement.setString(4, csvRecord.get(3));
                statement.setString(5, csvRecord.get(4));
                statement.setString(6, csvRecord.get(5));
                statement.setString(7, csvRecord.get(6));
                statement.setString(8, csvRecord.get(7));
                statement.setString(9, csvRecord.get(8));
                statement.setString(10, csvRecord.get(9));
                statement.setString(11, csvRecord.get(10));
                statement.setString(12, csvRecord.get(11));
                statement.setString(13, csvRecord.get(12));
                statement.setString(14, csvRecord.get(13));
                statement.setString(15, csvRecord.get(14));
                statement.setString(16, csvRecord.get(15));
                statement.setString(17, csvRecord.get(16));
                statement.setString(18, csvRecord.get(17));
                statement.setString(19, csvRecord.get(18));
                statement.setString(20, csvRecord.get(19));
                statement.setString(21, csvRecord.get(20));
                statement.setString(22, csvRecord.get(21));
                statement.setString(23, csvRecord.get(22));
                statement.setString(24, csvRecord.get(23));
                statement.setString(25, csvRecord.get(24));
                statement.setString(26, csvRecord.get(25));
                statement.setString(27, csvRecord.get(26));
                statement.setString(28, csvRecord.get(27));
                statement.setString(29, csvRecord.get(28));
                statement.setString(30, csvRecord.get(29));
                statement.setString(31, csvRecord.get(30));
                statement.setString(32, csvRecord.get(31));
                statement.setString(33, csvRecord.get(32));
                statement.setString(34, csvRecord.get(33));
                statement.setString(35, csvRecord.get(34));
                statement.setString(36, csvRecord.get(35));
                statement.setString(37, csvRecord.get(36));
                statement.setString(38, csvRecord.get(37));
                statement.setString(39, csvRecord.get(38));
                statement.setString(40, csvRecord.get(39));
                statement.setString(41, csvRecord.get(40));
                statement.setString(42, csvRecord.get(41));
                statement.setString(43, csvRecord.get(42));
                statement.setString(44, csvRecord.get(43));
                statement.executeUpdate();
            }

            System.out.println("Data imported successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
