package com.ruoyi.web.controller.newModule;

import com.ruoyi.newModule.domain.ModuleLoad;
import com.ruoyi.newModule.domain.ModuleOptimizeScheduling;
import com.ruoyi.newModule.domain.ModulePv;
import com.ruoyi.newModule.domain.ModuleWind;
import com.ruoyi.newModule.service.IModuleLoadService;
import com.ruoyi.newModule.service.IModuleOptimizeSchedulingService;
import com.ruoyi.newModule.service.IModulePvService;
import com.ruoyi.newModule.service.IModuleWindService;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicHeader;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.EntityUtils;
import org.joda.time.Days;
import org.joda.time.LocalDate;
import org.joda.time.LocalDateTime;
import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.*;
import java.net.URISyntaxException;
import java.sql.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class MapOfDataController {

    //历史数据
    //光伏功率的历史数据
    @Autowired
    private IModulePvService iModulePvService;

    @PostMapping("/getMapOfHistoryDataOfPv")
    public List<Double> getMapOfHistoryDataOfPv(@RequestBody Map<String, String> map) {
//        System.out.println(map.get("time"));

        List<Double> list = new ArrayList<>();
        String[] split_time = map.get("time").split("-");
        LocalDate newDate = new LocalDate(Integer.valueOf(split_time[0]), Integer.valueOf(split_time[1]), Integer.valueOf(split_time[2]));
        LocalDate starts = new LocalDate(2024, 1, 1);
        int days = Days.daysBetween(starts, newDate).getDays() * 24 + 1;
//        System.out.println(days);
        for (int i = days; i < days + 24; i++) {
            ModulePv modulePv = iModulePvService.selectModulePvById(i);
            Double pv1 = modulePv.getPv1() * 100;
            list.add(pv1);
        }

        return list;
    }


    //风电历史数据
    @Autowired
    private IModuleWindService iModuleWindService;

    @PostMapping("/getMapOfHistoryDataOfWind")
    public List<Double> getMapOfHistoryDataOfWind(@RequestBody Map<String, String> map) {
        List<Double> list = new ArrayList<>();
        String[] split_time = map.get("time").split("-");
        LocalDate newDate = new LocalDate(Integer.valueOf(split_time[0]), Integer.valueOf(split_time[1]), Integer.valueOf(split_time[2]));
        LocalDate starts = new LocalDate(2024, 1, 1);
        int days = Days.daysBetween(starts, newDate).getDays() * 24 + 1;
//        System.out.println(days);
        for (int i = days; i < days + 24; i++) {
            ModuleWind moduleWind = iModuleWindService.selectModuleWindById(i);
            Double wind1 = moduleWind.getWind1();
            list.add(wind1);
        }

        return list;
    }

    //负荷历史数据
    @Autowired
    private IModuleLoadService iModuleLoadService;

    @PostMapping("/getMapOfHistoryDataOfLoad")
    public List<Double> getMapOfHistoryDataOfLoad(@RequestBody Map<String, String> map) {
        List<Double> list = new ArrayList<>();
        String[] split_time = map.get("time").split("-");
        LocalDate newDate = new LocalDate(Integer.valueOf(split_time[0]), Integer.valueOf(split_time[1]), Integer.valueOf(split_time[2]));
        LocalDate starts = new LocalDate(2024, 1, 1);
        int days = Days.daysBetween(starts, newDate).getDays() * 24 + 1;
//        System.out.println(days);
        for (int i = days; i < days + 24; i++) {
            ModuleLoad moduleLoad = iModuleLoadService.selectModuleLoadById(i);
            Double load0 = moduleLoad.getLoad0();
            list.add(load0);
        }

        return list;
    }


    //预测数据
    //将数据库中数据转为csv格式
    public void setDataToCSV (String tableName, String fileName) {

        String url = "jdbc:mysql://localhost:3306/ry-vue";
        String user = "root";
        String password = "root";
        String query = "SELECT * FROM " + tableName;

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement statement = conn.createStatement();
             ResultSet resultSet = statement.executeQuery(query);
             FileWriter writer = new FileWriter(fileName + ".csv")) {

            // 获取结果集的元数据
            ResultSetMetaData metaData = resultSet.getMetaData();
            // 获取列数
            int columnCount = metaData.getColumnCount();

            // 写入表头
            for (int i = 1; i <= columnCount; i++) {
                writer.append(metaData.getColumnName(i));
                if (i < columnCount) {
                    writer.append(",");
                }
            }
            // 添加换行符，开始写入数据
            writer.append("\n");

            // 写入数据
            while (resultSet.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    writer.append(resultSet.getString(i));
                    if (i < columnCount) {
                        writer.append(",");
                    }
                }
                // 添加换行符，开始新的一行
                writer.append("\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    //检测文件夹中该文件存在否, 存在：删除
    public void fileExists(String path, String fileName) {
        File file = new File(path);
        if (file.exists()) {
            //文件存在
            boolean deleted = file.delete();  // 删除文件
        }
    }

    //光伏预测
    @PostMapping("/getMapOfForecastDataOfPv")
    public List<Double> getMapOfForecastDataOfPv(@RequestBody Map<String, String> map) {
//        List<Double> list = new ArrayList<>();
        String[] split_time = map.get("time").split("-");
        LocalDate newDate = new LocalDate(Integer.valueOf(split_time[0]), Integer.valueOf(split_time[1]), Integer.valueOf(split_time[2]));
        LocalDate starts = new LocalDate(2024, 1, 1);
        int days = (Days.daysBetween(starts, newDate).getDays() - 40) * 24 + 1;
        for (int i = days; i < days + 960; i++) {
            ModulePv modulePv = iModulePvService.selectModulePvById(i);
            Double pv1 = modulePv.getPv1();
//            list.add(pv1);
        }
        //将数据写入csv表格
//        writeCsv(list, "D:/1.csv");
        List<String> list = new ArrayList<>();
        list.add(map.get("method"));
        list.add("./dataset/Mydata/forecast/PV/1.csv");
        List<Double> forecastDataOfPv = null;
        int[] num1 = {1, 436, 0, 15};
        int[] num2 = {1, 513, 0, 17};
        int[] num3 = {1, 485, 0, 17};
        int[] num4 = {1, 477, 0, 17};
        int[] num5 = {2, 528, 1, 10};
        try {
            switch (map.get("method")) {
                case "ARIMA":
                    forecastDataOfPv = getForecastDataOfPv(list, num1);
                    break;
                case "SARIMA":
                    forecastDataOfPv = getForecastDataOfPv(list, num2);
                    break;
                case "ETS":
                    forecastDataOfPv = getForecastDataOfPv(list, num3);
                    break;
                case "SVR":
                    forecastDataOfPv = getForecastDataOfPv(list, num4);
                    break;
                case "Crossformer":
                    forecastDataOfPv = getForecastDataOfPv(list, num5);
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
//        for (int i = 0; i < forecastDataOfPv.size(); i++) {
//            if (forecastDataOfPv.get(i) < 0) {
//                forecastDataOfPv.set(i, 0.00);
//            }
//        }

        double[] arr = new double[24];
        for (int i = 0; i < forecastDataOfPv.size(); i++) {
            arr[i] = forecastDataOfPv.get(i);
        }
        quickSort(arr, 0, 23);

        System.out.println("****************");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        for (int i = 5; i < forecastDataOfPv.size(); i++) {
            forecastDataOfPv.set(i, forecastDataOfPv.get(i) - arr[0]);
        }

        return forecastDataOfPv;
    }

    public void quickSort(double[] arr,int startIndex,int endIndex){
        //递归结束条件为startIndex大于或等于endIndex
        if(startIndex>=endIndex){
            return;
        }

        //得到基准元素位置
        int pIndex=partition(arr,startIndex,endIndex);

        //根据基准元素分两部分进行递归排序
        quickSort(arr,startIndex,pIndex-1);
        quickSort(arr,pIndex+1,endIndex);
    }

    /*
     * 分治法（双边循环法）
     * arr  待排序数组
     * startIndex  起始下标
     * endIndex  结束下标
     * */
    public int partition(double[] arr,int startIndex,int endIndex) {
        double p=arr[startIndex];//基准元素(可取随机位置)
        int l=startIndex;//左指针
        int r=endIndex;//右指针

        while(l!=r){
            //控制右指针向左移动，找到小于基准元素的那个数
            while((l<r)&&(arr[r]>p)){
                r--;
            }
            //控制左指针向右移动，找到大于基准元素的那个数
            while((l<r)&&(arr[l]<=p)){
                l++;
            }
            //交换l指针和r指针所指的元素
            if(l<r){
                double tmp=arr[l];
                arr[l]=arr[r];
                arr[r]=tmp;
            }
        }

        //交换基准元素和重合点的元素
        arr[startIndex]=arr[l];
        arr[l]=p;
        return l;
    }

    //将数据写入csv表格
    public void writeCsv(List<Double> list, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
             CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT.withHeader("forecast"))) {

            for (Double value : list) {
                csvPrinter.printRecord(value);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //调用python代码预测 1
    public List<Double> getForecastDataOfPv (List<String> list, int[] num) throws Exception {
        //调用python
        CloseableHttpClient httpClient = HttpClients.createDefault();
        URIBuilder uriBuilder = new URIBuilder("http://127.0.0.1:5000/predict");
        HttpPost httpPost = new HttpPost(uriBuilder.build());

        // 创建JSON数组
        JSONArray jsonArray = new JSONArray(list);

        // 设置请求主体
        StringEntity entity = new StringEntity(jsonArray.toString());
        entity.setContentType("application/json");
        httpPost.setEntity(entity);

        String content_data = "";
        List<Double> result = new ArrayList<>();
        try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                HttpEntity responseEntity = response.getEntity();
                if (responseEntity != null) {
                    String content = EntityUtils.toString(responseEntity);
                    content_data = content;
                    System.out.println(content);
                    String substring = content.substring(num[0], num[1]);
                    System.out.println(substring);

                    String[] split = substring.split(",");
                    String substring1 = "";
                    for (int i = 0; i < split.length; i++) {
                        substring1 = split[i].substring(num[2], num[3]);
                        result.add(Double.valueOf(substring1));
                        System.out.println(substring1);
                    }
                }
            } else {
                System.out.println("Error: " + statusCode);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println(e);
        } finally {
            try {
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return result;

    }

    //调用python代码预测2
//    public List<Double> getForecastDataOfPv (List<Double> list) throws Exception {
//        //调用python
//        CloseableHttpClient httpClient = HttpClients.createDefault();
//        URIBuilder uriBuilder = new URIBuilder("http://127.0.0.1:5000/predict");
//        HttpPost httpPost = new HttpPost(uriBuilder.build());
//        List<Double> result = new ArrayList<>();
//        try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
//            int statusCode = response.getStatusLine().getStatusCode();
//            if (statusCode == 200) {
//                HttpEntity entity  = response.getEntity();
//                if (entity != null) {
//                    String content = EntityUtils.toString(entity);
//                    System.out.println(content);
//                    String substring = content.substring(12, 528);
//                    System.out.println(substring);
//
//                    String[] split = substring.split(",");
//                    String substring1 = "";
//                    for (int i = 0; i < split.length; i++) {
//                        substring1 = split[i].substring(1, 19);
//                        result.add(Double.valueOf(substring1));
//                        System.out.println(substring1);
//                    }
//                }
//            } else {
//                System.out.println("Error: " + statusCode);
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//            System.out.println(e);
//        } finally {
//            try {
//                httpClient.close();
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//
//        return result;
//    }


    //风电预测
    @PostMapping("/getMapOfForecastDataOfWind")
    public List<Double> getMapOfForecastDataOfWind(@RequestBody Map<String, String> map) {
        List<Double> list = new ArrayList<>();
        String[] split_time = map.get("time").split("-");
        LocalDate newDate = new LocalDate(Integer.valueOf(split_time[0]), Integer.valueOf(split_time[1]), Integer.valueOf(split_time[2]));
        LocalDate starts = new LocalDate(2024, 1, 1);
        int days = (Days.daysBetween(starts, newDate).getDays() - 40) * 24 + 1;
        for (int i = days; i < days + 960; i++) {
            ModuleWind moduleWind = iModuleWindService.selectModuleWindById(i);
            Double wind1 = moduleWind.getWind1();
            list.add(wind1);
        }
        //将数据写入csv表格
        writeCsv(list, "D:/1.csv");
        List<Double> forecastDataOfWind = null;
        try {
            forecastDataOfWind = getForecastDataOfWind(list);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return forecastDataOfWind;
    }

    public List<Double> getForecastDataOfWind (List<Double> list) throws Exception {
        //调用python
        CloseableHttpClient httpClient = HttpClients.createDefault();
        URIBuilder uriBuilder = new URIBuilder("http://127.0.0.1:5000/predict");
        HttpPost httpPost = new HttpPost(uriBuilder.build());
        List<Double> result = new ArrayList<>();
        try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                HttpEntity entity  = response.getEntity();
                if (entity != null) {
                    String content = EntityUtils.toString(entity);
                    System.out.println(content);
                    String substring = content.substring(12, 507);
                    System.out.println(substring);

                    String[] split = substring.split(",");
                    String substring1 = "";
                    for (int i = 0; i < split.length; i++) {
                        substring1 = split[i].substring(1, 10);
                        result.add(Double.valueOf(substring1));
                        System.out.println(substring1);
                    }
                }
            } else {
                System.out.println("Error: " + statusCode);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println(e);
        } finally {
            try {
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return result;
    }


    //负荷预测
    @PostMapping("/getMapOfForecastDataOfLoad")
    public List<Double> getMapOfForecastDataOfLoad(@RequestBody Map<String, String> map) {
        List<Double> list = new ArrayList<>();
        String[] split_time = map.get("time").split("-");
        LocalDate newDate = new LocalDate(Integer.valueOf(split_time[0]), Integer.valueOf(split_time[1]), Integer.valueOf(split_time[2]));
        LocalDate starts = new LocalDate(2024, 1, 1);
        int days = (Days.daysBetween(starts, newDate).getDays() - 40) * 24 + 1;
        for (int i = days; i < days + 960; i++) {
            ModuleLoad moduleLoad = iModuleLoadService.selectModuleLoadById(i);
            Double load0 = moduleLoad.getLoad0();
            list.add(load0);
        }
        //将数据写入csv表格
        writeCsv(list, "D:/1.csv");
        List<Double> forecastDataOfLoad = null;
        try {
            forecastDataOfLoad = getForecastDataOfLoad(list);
        } catch (Exception e) {
            e.printStackTrace();
        }

        double[] arr = new double[24];
        for (int i = 0; i < forecastDataOfLoad.size(); i++) {
            arr[i] = forecastDataOfLoad.get(i);
        }
        quickSort(arr, 0, 23);

        System.out.println("****************");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        for (int i = 0; i < forecastDataOfLoad.size(); i++) {
            forecastDataOfLoad.set(i, forecastDataOfLoad.get(i) - arr[0]);
        }

        return forecastDataOfLoad;
    }

    public List<Double> getForecastDataOfLoad (List<Double> list) throws Exception {
        //调用python
        CloseableHttpClient httpClient = HttpClients.createDefault();
        URIBuilder uriBuilder = new URIBuilder("http://127.0.0.1:5000/predict");
        HttpPost httpPost = new HttpPost(uriBuilder.build());
        List<Double> result = new ArrayList<>();
        try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                HttpEntity entity  = response.getEntity();
                if (entity != null) {
                    String content = EntityUtils.toString(entity);
                    System.out.println(content);
                    String substring = content.substring(12, 529);
                    System.out.println(substring);

                    String[] split = substring.split(",");
                    String substring1 = "";
                    for (int i = 0; i < split.length; i++) {
                        substring1 = split[i].substring(1, 10);
                        result.add(Double.valueOf(substring1));
                        System.out.println(substring1);
                    }
                }
            } else {
                System.out.println("Error: " + statusCode);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println(e);
        } finally {
            try {
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return result;
    }


    //优化调度
    @Autowired
    private IModuleOptimizeSchedulingService iModuleOptimizeSchedulingService;

//    @PostMapping("/getOptimizeScheduling")
//    public List<List> getOptimizeScheduling (@RequestBody Map<String, String> map) throws Exception {
//        List<List> list = new ArrayList<>();
//        List<Double> list1 = new ArrayList<>();
//        List<Double> list2 = new ArrayList<>();
//        List<Double> list3 = new ArrayList<>();
//        List<Double> list4 = new ArrayList<>();
//        List<Double> list5 = new ArrayList<>();
//        List<Double> list6 = new ArrayList<>();
//
//
//        //调用python代码
////        CloseableHttpClient httpClient = HttpClients.createDefault();
////        URIBuilder uriBuilder = new URIBuilder("http://127.0.0.1:5000/optimize");
////        HttpPost httpPost = new HttpPost(uriBuilder.build());
////
////        // 创建一个 JSON 格式的请求体
////        String jsonBody = "{\"load\":[1],\"unit_cost\":[1],\"unit_profit\":[1],\"forecast_wt\":[1],\"forecast_pv\":[1]}";
////        StringEntity entity = new StringEntity(jsonBody, "UTF-8");
////        entity.setContentType(new BasicHeader(HTTP.CONTENT_TYPE, "application/json"));
////
////        httpPost.setEntity(entity);
////
////        String content_data = "";
////        try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
////            int statusCode = response.getStatusLine().getStatusCode();
////            if (statusCode == 200) {
////                HttpEntity responseEntity  = response.getEntity();
////                if (entity != null) {
////                    String content = EntityUtils.toString(responseEntity);
////                    content_data = content;
////                }
////            } else {
////                System.out.println("Error: " + statusCode);
////            }
////        } catch (IOException e) {
////            e.printStackTrace();
////            System.out.println(e);
////        } finally {
////            try {
////                httpClient.close();
////            } catch (IOException e) {
////                e.printStackTrace();
////            }
////        }
//
////        setDataToDatabase();
//
//        for (int i = 1; i <= 96 ; i++) {
//            ModuleOptimizeScheduling moduleOptimizeScheduling = iModuleOptimizeSchedulingService.selectModuleOptimizeSchedulingById(i);
//            Double time = moduleOptimizeScheduling.getTime();
//            Double load = moduleOptimizeScheduling.getLoad();
//            Double grid = moduleOptimizeScheduling.getGrid();
//            Double wind = moduleOptimizeScheduling.getWind();
//            Double pv = moduleOptimizeScheduling.getPv();
//            Double battery = moduleOptimizeScheduling.getBattery();
//            list1.add(time);
//            list2.add(load);
//            list3.add(grid);
//            list4.add(wind);
//            list5.add(pv);
//            list6.add(battery);
//        }
//
//        list.add(list1);
//        list.add(list2);
//        list.add(list3);
//        list.add(list4);
//        list.add(list5);
//        list.add(list6);
//
//        return list;
//
//
//    }

    @PostMapping("/getOptimizeScheduling")
    public Map<String, List<Double>> getOptimizeScheduling (@RequestBody Map<String, String> map) throws Exception {

        String method = map.get("method");
        System.out.println(method);
        List<String> list = new ArrayList<>();
        String path = "";
        Map<String, List<Double>> dataOfCSV = new HashMap<>();
                switch (method) {
            case "optimize_mix":
                list.add("optimize_mix");
                useOptimizeScheduling(list);
                path = "E://taili//Time-Series-Library-noData//results_Scenario_5.csv";
                dataOfCSV = getDataOfCSV(path);
                break;
            case "optimize_pso":
                list.add("optimize_pso");
                useOptimizeScheduling(list);
                path = "E://taili//Time-Series-Library-noData//results_scenario_csv.csv";
                dataOfCSV = getDataOfCSV(path);
                break;
            default:
                break;
        }

        return dataOfCSV;

    }

    //从表格中拿到数据
    public Map<String, List<Double>> getDataOfCSV(String path) {
        String csvFile = path; // 替换为你的CSV文件路径

        Map<String, List<Double>> columnLists = new HashMap<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(csvFile));
            String line;

            // 读取第一行以获取列名
            line = br.readLine();
            String[] headers = line.split(","); // 假设CSV文件的分隔符是逗号
            for (String header : headers) {
                columnLists.put(header.trim(), new ArrayList<>()); // 创建以列名为键的List<Double>
            }

            // 读取剩余的数据行
            while ((line = br.readLine()) != null) {
                String[] data = line.split(","); // 假设CSV文件的分隔符是逗号
                for (int i = 0; i < headers.length; i++) {
                    try {
                        columnLists.get(headers[i].trim()).add(Double.parseDouble(data[i].trim()));
                    } catch (NumberFormatException e) {
                        System.out.println("Error parsing double for column '" + headers[i] + "': " + data[i]);
                    }
                }
            }

            br.close();

            // 打印数据以验证
            DecimalFormat decimalFormat = new DecimalFormat("#.###"); // 创建DecimalFormat对象，设置三位小数
            for (Map.Entry<String, List<Double>> entry : columnLists.entrySet()) {
                System.out.println("Column: " + entry.getKey());
                for (Double value : entry.getValue()) {
                    System.out.print(decimalFormat.format(value) + " ");
                }
                System.out.println();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return columnLists;
    }

    //调用python实现优化调度
    public void useOptimizeScheduling(List<String> list)  throws Exception {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        URIBuilder uriBuilder = new URIBuilder("http://127.0.0.1:5000/optimize");
        HttpPost httpPost = new HttpPost(uriBuilder.build());

        // 创建JSON数组
        com.alibaba.fastjson2.JSONArray jsonArray = new com.alibaba.fastjson2.JSONArray(list);

        // 设置请求主体
        StringEntity entity = new StringEntity(jsonArray.toString());
        entity.setContentType("application/json");
        httpPost.setEntity(entity);

        String content_data = "";
        try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                HttpEntity responseEntity  = response.getEntity();
                if (entity != null) {
                    String content = EntityUtils.toString(responseEntity);
                    content_data = content;
                }
            } else {
                System.out.println("Error: " + statusCode);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println(e);
        } finally {
            try {
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    //将表格中的数据存到数据库中
    public void setDataToDatabase () {
        String jdbcUrl = "jdbc:mysql://localhost:3306/ry-vue";
        String username = "root";
        String password = "root";
        //先查看表格中有无数据
        ModuleOptimizeScheduling moduleOptimizeScheduling = iModuleOptimizeSchedulingService.selectModuleOptimizeSchedulingById(1);
        if (moduleOptimizeScheduling.getLoad() != null) {
            //有数据：删除
            try {
                // 加载并注册JDBC驱动
                Class.forName("com.mysql.cj.jdbc.Driver");

                // 建立数据库连接
                Connection conn = DriverManager.getConnection(jdbcUrl, username, password);

                // 创建Statement对象来执行SQL语句
                Statement stmt = conn.createStatement();

                // 删除表
                String dropTableSQL = "DROP TABLE IF EXISTS module_optimize_scheduling";
                stmt.executeUpdate(dropTableSQL);

                // 创建新表
                String createTableSQL = "CREATE TABLE module_optimize_scheduling (" +
                        "id INT PRIMARY KEY AUTO_INCREMENT, " +
                        "`time` DOUBLE, `load` DOUBLE, grid DOUBLE, wind DOUBLE, pv DOUBLE, battery DOUBLE)";
                stmt.executeUpdate(createTableSQL);

                // 关闭Statement和Connection
                stmt.close();
                conn.close();

                System.out.println("Table dropped and re-created successfully.");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        //无数据：从csv文件中导入
        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
             Reader reader = new FileReader("F:\\project\\Time-Series-Library-noData\\results_Scenario_5.csv");
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {

            String sql = "INSERT INTO module_optimize_scheduling (`time`, `Load`, grid, wind, pv, battery) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);

            for (CSVRecord csvRecord : csvParser) {
                statement.setString(1, csvRecord.get(0));
                statement.setString(2, csvRecord.get(1));
                statement.setString(3, csvRecord.get(2));
                statement.setString(4, csvRecord.get(3));
                statement.setString(5, csvRecord.get(4));
                statement.setString(6, csvRecord.get(5));
                statement.executeUpdate();
            }

            System.out.println("Data imported successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
