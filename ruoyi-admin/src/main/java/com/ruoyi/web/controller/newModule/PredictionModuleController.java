package com.ruoyi.web.controller.newModule;


import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.newModule.domain.ModuleWeatherData;
import com.ruoyi.newModule.service.IModuleWeatherDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.ruoyi.common.utils.PageUtils.startPage;

/**
 * 预测模块
 *
 * @author User
 */

@RestController
public class PredictionModuleController extends BaseController {

    @Autowired
    IModuleWeatherDataService moduleWeatherDataService;

    /**
     * 数据展示
     * @param moduleWeatherData
     * @return
     */
    @GetMapping("/dataDisplay")
    public TableDataInfo dataDisplay(ModuleWeatherData moduleWeatherData) {
        startPage();
        List<ModuleWeatherData> list = moduleWeatherDataService.selectModuleWeatherDataList(moduleWeatherData);
        return getDataTable(list);
    }

    /**
     * 调用python代码进行预测
     * @param method
     * @param target
     * @return
     */
    private static String sendHttpRequest(String method, String target) {

        StringBuilder response = new StringBuilder();

        try {
            URL url = new URL("http://127.0.0.1:5000/predict");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            // 允许输出请求体
            connection.setDoOutput(true);
            // 设置请求头
            connection.setRequestProperty("Content-Type", "application/json");

            // 构造 JSON 请求体
//            String jsonInputString = "{\"method\":\"ARIMA\",\"data_path\":\"./dataset/Mydata/forecast/PV/1.csv\"}";
//            String jsonInputString = "{\"method\":\"Crossformer\",\"data_path\":\"./dataset/Mydata/rye_data1.csv\",\"target\":\"pv_production\"}";

//            String method = "ARIMA";
//            String target = "pv_production";
            String dataPath = "./dataset/Mydata/rye_data1.csv";
            String jsonInputString = "{\"method\":\"" + method + "\",\"data_path\":\"" + dataPath + "\",\"target\":\"" + target + "\"}";


            try (DataOutputStream wr = new DataOutputStream(connection.getOutputStream())) {
                wr.write(jsonInputString.getBytes(StandardCharsets.UTF_8));
            }

            // 发送请求并获取响应
            int responseCode = connection.getResponseCode();
            System.out.println("Response Code: " + responseCode);

            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String inputLine;

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // 打印响应内容
            System.out.println("Response: " + response.toString());
            System.out.println("Response: " + response);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return response.toString();
    }


    /**
     * 光伏、风电、负荷预测接口
     * @param map
     * @return
     */

    @PostMapping("/pvButton")
    public List<Double> pvPrediction(@RequestBody Map<String, String> map) {
        String method = map.get("method");
        String target = "pv_production";

        List<Double> list = new ArrayList<>();
        String data = sendHttpRequest(method, target);
//        System.out.println(data);
        // 移除字符串中的方括号
        // 使用正则表达式移除 '[' 和 ']'
        data = data.replaceAll("[\\[\\]]", "");
        // 按逗号分割字符串
        String[] parts = data.split(",");
        // 将分割后的字符串转换为数字
        for (String part : parts) {
            // 转换为 double 类型
            double number = Double.parseDouble(part.trim());
            list.add(number);
//            System.out.println(number);
        }

        return list;


    }

    @PostMapping("/windButton")
    public List<Double> windPrediction(@RequestBody Map<String, String> map) {
        String method = map.get("method");
        String target = "wind_production";

        List<Double> list = new ArrayList<>();
        String data = sendHttpRequest(method, target);
//        System.out.println(data);
        // 移除字符串中的方括号
        // 使用正则表达式移除 '[' 和 ']'
        data = data.replaceAll("[\\[\\]]", "");
        // 按逗号分割字符串
        String[] parts = data.split(",");
        // 将分割后的字符串转换为数字
        for (String part : parts) {
            // 转换为 double 类型
            double number = Double.parseDouble(part.trim());
            list.add(number);
//            System.out.println(number);
        }

        return list;


    }

    @PostMapping("/loadButton")
    public List<Double> loadPrediction(@RequestBody Map<String, String> map) {
        String method = map.get("method");
        String target = "consumption";

        List<Double> list = new ArrayList<>();
        String data = sendHttpRequest(method, target);
//        System.out.println(data);
        // 移除字符串中的方括号
        data = data.replaceAll("[\\[\\]]", "");  // 使用正则表达式移除 '[' 和 ']'
        // 按逗号分割字符串
        String[] parts = data.split(",");
        // 将分割后的字符串转换为数字
        for (String part : parts) {
            double number = Double.parseDouble(part.trim());  // 转换为 double 类型
            list.add(number);
//            System.out.println(number);
        }

        return list;

    }


    /**
     * 相关性分析数据展示
     */
    public void correlationAnalysis() {



    }

}
