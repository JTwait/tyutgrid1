package com.ruoyi.newModule.util;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.Reader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class csvUtil {

    public static void main(String[] args) {

        String jdbcUrl = "jdbc:mysql://localhost:3306/ry-vue";
        String username = "root";
        String password = "root";

        // 创建表格的SQL语句
        String createTableSQL = "CREATE TABLE IF NOT EXISTS module_data ("
                + "time datetime NOT NULL, "
                + "pv_production double, "
                + "wind_production double, "
                + "consumption double, "
                + "spot_market_price double, "
                + "precip_1h double, "
                + "precip_type double, "
                + "prob_precip_1h double, "
                + "clear_sky_rad double, "
                + "clear_sky_energy_1h double, "
                + "diffuse_rad double, "
                + "diffuse_rad_1h double, "
                + "direct_rad double, "
                + "direct_rad_1h double, "
                + "global_rad double, "
                + "global_rad_1h double, "
                + "sunshine_duration_1h double, "
                + "sun_azimuth double, "
                + "sun_elevation double, "
                + "low_cloud_cover double, "
                + "medium_cloud_cover double, "
                + "high_cloud_cover double, "
                + "total_cloud_cover double, "
                + "effective_cloud_cover double, "
                + "temp double, "
                + "relative_humidity_2m double, "
                + "dew_point_2m double, "
                + "wind_speed_2m double, "
                + "wind_dir_2m double, "
                + "t_10m double, "
                + "relative_humidity_10m double, "
                + "dew_point_10m double, "
                + "wind_speed_10m double, "
                + "wind_dir_10m double, "
                + "t_50m double, "
                + "relative_humidity_50m double, "
                + "dew_point_50m double, "
                + "wind_speed_50m double, "
                + "wind_dir_50m double, "
                + "t_100m double, "
                + "relative_humidity_100m double, "
                + "dew_point_100m double, "
                + "wind_speed_100m double, "
                + "wind_dir_100m double, "
                + "PRIMARY KEY (time) "
                + ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4";


        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
             Reader reader = new FileReader("F:\\Users\\lenovo\\Desktop\\data\\load1.csv");
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {

            String sql = "INSERT INTO module_data (time, pv_production, wind_production, consumption, spot_market_price, precip_1h, precip_type, prob_precip_1h, clear_sky_rad, clear_sky_energy_1h, diffuse_rad, diffuse_rad_1h, direct_rad, direct_rad_1h, global_rad, global_rad_1h, sunshine_duration_1h, sun_azimuth, sun_elevation, low_cloud_cover, medium_cloud_cover, high_cloud_cover, total_cloud_cover, effective_cloud_cover, temp, relative_humidity_2m, dew_point_2m, wind_speed_2m, wind_dir_2m, t_10m, relative_humidity_10m, dew_point_10m, wind_speed_10m, wind_dir_10m, t_50m, relative_humidity_50m, dew_point_50m, wind_speed_50m, wind_dir_50m, t_100m, relative_humidity_100m, dew_point_100m, wind_speed_100m, wind_dir_100m) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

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
                statement.executeUpdate();
            }

            System.out.println("Data imported successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}
