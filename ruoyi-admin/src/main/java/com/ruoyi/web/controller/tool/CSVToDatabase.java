package com.ruoyi.web.controller.tool;

import java.io.Reader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

public class CSVToDatabase {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/ry-vue";
    private static final String USER = "root";
    private static final String PASS = "root";

    public static void main(String[] args) {
        String csvFile = "F://Users//lenovo//Desktop//rye_data1.csv"; // CSV文件路径

        // 连接数据库
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Reader reader = new FileReader(csvFile)) {

            // 使用Apache Commons CSV解析CSV文件
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.withHeader().parse(reader);

            // 准备SQL插入语句
            String sql = "INSERT INTO module_weather_data (time, pv_production, wind_production, consumption, spot_market_price, " +
                         "precip_1h_mm, precip_type_idx, prob_precip_1h, clear_sky_rad_w, clear_sky_energy_1h_j, " +
                         "diffuse_rad_w, diffuse_rad_1h_wh, direct_rad_w, direct_rad_1h_wh, global_rad_w, global_rad_1h_wh, " +
                         "sunshine_duration_1h_min, sun_azimuth_d, sun_elevation_d, low_cloud_cover_p, medium_cloud_cover_p, " +
                         "high_cloud_cover_p, total_cloud_cover_p, effective_cloud_cover_p, temp, relative_humidity_2m_p, " +
                         "dew_point_2m_c, wind_speed_2m_ms, wind_dir_2m_d, t_10m_c, relative_humidity_10m_p, dew_point_10m_c, " +
                         "wind_speed_10m_ms, wind_dir_10m_d, t_50m_c, relative_humidity_50m_p, dew_point_50m_c, wind_speed_50m_ms, " +
                         "wind_dir_50m_d, t_100m_c, relative_humidity_100m_p, dew_point_100m_c, wind_speed_100m_ms, wind_dir_100m_d) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement pstmt = conn.prepareStatement(sql);

            // 遍历CSV记录并插入数据库
            for (CSVRecord record : records) {
                pstmt.setString(1, record.get("time"));
                pstmt.setFloat(2, Float.parseFloat(record.get("pv_production")));
                pstmt.setFloat(3, Float.parseFloat(record.get("wind_production")));
                pstmt.setFloat(4, Float.parseFloat(record.get("consumption")));
                pstmt.setFloat(5, Float.parseFloat(record.get("spot_market_price")));
                pstmt.setFloat(6, Float.parseFloat(record.get("precip_1h:mm")));
                pstmt.setFloat(7, Float.parseFloat(record.get("precip_type:idx")));
                pstmt.setFloat(8, Float.parseFloat(record.get("prob_precip_1h:p")));
                pstmt.setFloat(9, Float.parseFloat(record.get("clear_sky_rad:W")));
                pstmt.setFloat(10, Float.parseFloat(record.get("clear_sky_energy_1h:J")));
                pstmt.setFloat(11, Float.parseFloat(record.get("diffuse_rad:W")));
                pstmt.setFloat(12, Float.parseFloat(record.get("diffuse_rad_1h:Wh")));
                pstmt.setFloat(13, Float.parseFloat(record.get("direct_rad:W")));
                pstmt.setFloat(14, Float.parseFloat(record.get("direct_rad_1h:Wh")));
                pstmt.setFloat(15, Float.parseFloat(record.get("global_rad:W")));
                pstmt.setFloat(16, Float.parseFloat(record.get("global_rad_1h:Wh")));
                pstmt.setFloat(17, Float.parseFloat(record.get("sunshine_duration_1h:min")));
                pstmt.setFloat(18, Float.parseFloat(record.get("sun_azimuth:d")));
                pstmt.setFloat(19, Float.parseFloat(record.get("sun_elevation:d")));
                pstmt.setFloat(20, Float.parseFloat(record.get("low_cloud_cover:p")));
                pstmt.setFloat(21, Float.parseFloat(record.get("medium_cloud_cover:p")));
                pstmt.setFloat(22, Float.parseFloat(record.get("high_cloud_cover:p")));
                pstmt.setFloat(23, Float.parseFloat(record.get("total_cloud_cover:p")));
                pstmt.setFloat(24, Float.parseFloat(record.get("effective_cloud_cover:p")));
                pstmt.setFloat(25, Float.parseFloat(record.get("temp")));
                pstmt.setFloat(26, Float.parseFloat(record.get("relative_humidity_2m:p")));
                pstmt.setFloat(27, Float.parseFloat(record.get("dew_point_2m:C")));
                pstmt.setFloat(28, Float.parseFloat(record.get("wind_speed_2m:ms")));
                pstmt.setFloat(29, Float.parseFloat(record.get("wind_dir_2m:d")));
                pstmt.setFloat(30, Float.parseFloat(record.get("t_10m:C")));
                pstmt.setFloat(31, Float.parseFloat(record.get("relative_humidity_10m:p")));
                pstmt.setFloat(32, Float.parseFloat(record.get("dew_point_10m:C")));
                pstmt.setFloat(33, Float.parseFloat(record.get("wind_speed_10m:ms")));
                pstmt.setFloat(34, Float.parseFloat(record.get("wind_dir_10m:d")));
                pstmt.setFloat(35, Float.parseFloat(record.get("t_50m:C")));
                pstmt.setFloat(36, Float.parseFloat(record.get("relative_humidity_50m:p")));
                pstmt.setFloat(37, Float.parseFloat(record.get("dew_point_50m:C")));
                pstmt.setFloat(38, Float.parseFloat(record.get("wind_speed_50m:ms")));
                pstmt.setFloat(39, Float.parseFloat(record.get("wind_dir_50m:d")));
                pstmt.setFloat(40, Float.parseFloat(record.get("t_100m:C")));
                pstmt.setFloat(41, Float.parseFloat(record.get("relative_humidity_100m:p")));
                pstmt.setFloat(42, Float.parseFloat(record.get("dew_point_100m:C")));
                pstmt.setFloat(43, Float.parseFloat(record.get("wind_speed_100m:ms")));
                pstmt.setFloat(44, Float.parseFloat(record.get("wind_dir_100m:d")));

                pstmt.addBatch();
            }

            // 执行批量插入
            pstmt.executeBatch();
            System.out.println("数据导入完成！");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
