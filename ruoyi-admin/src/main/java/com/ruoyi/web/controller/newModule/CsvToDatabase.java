package com.ruoyi.web.controller.newModule;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class CsvToDatabase {

    // 数据库连接信息
    private static final String DB_URL = "jdbc:mysql://localhost:3306/ry-vue";
    private static final String USER = "root";
    private static final String PASS = "root";

    public static void main(String[] args) {
        // CSV文件路径
        String csvFilePath = "D://User//Desktop//correlation_analysis.csv";

        // 连接到数据库
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            // 创建表
            createTable(conn);

            // 导入CSV数据
            importCsvData(conn, csvFilePath);

            System.out.println("数据导入完成！");
        } catch (SQLException e) {
            System.out.println("数据库连接失败：" + e.getMessage());
        } catch (IOException e) {
            System.out.println("文件读取失败：" + e.getMessage());
        }
    }

    private static void createTable(Connection conn) throws SQLException {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS correlation_analysis (" +
                "pv_production DOUBLE, " +
                "wind_production DOUBLE, " +
                "consumption DOUBLE, " +
                "spot_market_price DOUBLE, " +
                "precip_1h_mm DOUBLE, " +
                "precip_type_idx DOUBLE, " +
                "prob_precip_1h_p DOUBLE, " +
                "clear_sky_rad_W DOUBLE, " +
                "clear_sky_energy_1h_J DOUBLE, " +
                "diffuse_rad_W DOUBLE, " +
                "diffuse_rad_1h_Wh DOUBLE, " +
                "direct_rad_W DOUBLE, " +
                "direct_rad_1h_Wh DOUBLE, " +
                "global_rad_W DOUBLE, " +
                "global_rad_1h_Wh DOUBLE, " +
                "sunshine_duration_1h_min DOUBLE, " +
                "sun_azimuth_d DOUBLE, " +
                "sun_elevation_d DOUBLE, " +
                "low_cloud_cover_p DOUBLE, " +
                "medium_cloud_cover_p DOUBLE, " +
                "high_cloud_cover_p DOUBLE, " +
                "total_cloud_cover_p DOUBLE, " +
                "effective_cloud_cover_p DOUBLE, " +
                "temp DOUBLE, " +
                "relative_humidity_2m_p DOUBLE, " +
                "dew_point_2m_C DOUBLE, " +
                "wind_speed_2m_ms DOUBLE, " +
                "wind_dir_2m_d DOUBLE, " +
                "t_10m_C DOUBLE, " +
                "relative_humidity_10m_p DOUBLE, " +
                "dew_point_10m_C DOUBLE, " +
                "wind_speed_10m_ms DOUBLE, " +
                "wind_dir_10m_d DOUBLE, " +
                "t_50m_C DOUBLE, " +
                "relative_humidity_50m_p DOUBLE, " +
                "dew_point_50m_C DOUBLE, " +
                "wind_speed_50m_ms DOUBLE, " +
                "wind_dir_50m_d DOUBLE, " +
                "t_100m_C DOUBLE, " +
                "relative_humidity_100m_p DOUBLE, " +
                "dew_point_100m_C DOUBLE, " +
                "wind_speed_100m_ms DOUBLE, " +
                "wind_dir_100m_d DOUBLE" +
                ")";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createTableSQL);
            System.out.println("表创建成功！");
        } catch (SQLException e) {
            System.out.println("表创建失败：" + e.getMessage());
        }
    }

    private static void importCsvData(Connection conn, String csvFilePath) throws IOException, SQLException {
        String insertSQL = "INSERT INTO correlation_analysis (" +
                "pv_production, wind_production, consumption, spot_market_price, precip_1h_mm, precip_type_idx, " +
                "prob_precip_1h_p, clear_sky_rad_W, clear_sky_energy_1h_J, diffuse_rad_W, diffuse_rad_1h_Wh, " +
                "direct_rad_W, direct_rad_1h_Wh, global_rad_W, global_rad_1h_Wh, sunshine_duration_1h_min, " +
                "sun_azimuth_d, sun_elevation_d, low_cloud_cover_p, medium_cloud_cover_p, high_cloud_cover_p, " +
                "total_cloud_cover_p, effective_cloud_cover_p, temp, relative_humidity_2m_p, dew_point_2m_C, " +
                "wind_speed_2m_ms, wind_dir_2m_d, t_10m_C, relative_humidity_10m_p, dew_point_10m_C, wind_speed_10m_ms, " +
                "wind_dir_10m_d, t_50m_C, relative_humidity_50m_p, dew_point_50m_C, wind_speed_50m_ms, wind_dir_50m_d, " +
                "t_100m_C, relative_humidity_100m_p, dew_point_100m_C, wind_speed_100m_ms, wind_dir_100m_d" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath));
             PreparedStatement ps = conn.prepareStatement(insertSQL)) {

            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false; // 跳过表头
                    continue;
                }

                String[] values = line.split(",");

                // 确保每个参数都有值
                for (int i = 0; i < 43; i++) { // 44是列的数量
                    try {
                        ps.setDouble(i + 1, Double.parseDouble(values[i]));
                    } catch (NumberFormatException e) {
                        ps.setDouble(i + 1, 0.0); // 如果解析失败，设置为默认值0.0
                    } catch (ArrayIndexOutOfBoundsException e) {
                        ps.setDouble(i + 1, 0.0); // 如果列数不足，设置为默认值0.0
                    }
                }

                ps.addBatch();
            }

            ps.executeBatch();
            System.out.println("数据导入成功！");
        } catch (SQLException e) {
            System.out.println("数据导入失败：" + e.getMessage());
        }
    }
}