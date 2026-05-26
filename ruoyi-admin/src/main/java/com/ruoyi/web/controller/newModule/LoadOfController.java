package com.ruoyi.web.controller.newModule;


import com.ruoyi.newModule.domain.SysLoad;
import com.ruoyi.newModule.service.ISysLoadService;
import org.apache.http.entity.StringEntity;
import org.json.JSONArray;
import com.ruoyi.newModule.domain.ModuleLoad;
import com.ruoyi.newModule.service.IModuleLoadService;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.joda.time.Days;
import org.joda.time.LocalDate;
import org.joda.time.LocalDateTime;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.io.IOException;
import java.util.*;


@RestController
public class LoadOfController {

    @Autowired
    private IModuleLoadService moduleLoadService;

    @Autowired
    private ISysLoadService loadService;

    int numm = 332;

    //负荷数据展示
    @PostMapping("/getDataOfLoad")
    public List<List> getDataOfLoad(@RequestBody Map<String, String> map) {
        String[] split = map.get("time").split("T");
        String[] split_time = split[0].split("-");
        LocalDate localDate = new LocalDate();
        int hourOfDay = new LocalDateTime().getHourOfDay();
        LocalDate history = localDate.minusDays(numm);
        LocalDate starts = new LocalDate(Integer.valueOf(split_time[0]), Integer.valueOf(split_time[1]), Integer.valueOf(split_time[2]));
        int days = Days.daysBetween(history, starts).getDays();
        if (days < 0) {
            days = Days.daysBetween(starts, history).getDays();
            while (days > this.numm) {
                days = days - this.numm;
            }
        }
        days *= 24;
        List<List> doubles = new ArrayList<>();
        List<Double> listOFLoad0 = new ArrayList<>();
        List<Double> listOFLoad2 = new ArrayList<>();
        List<Double> listOFLoad3 = new ArrayList<>();
        List<Double> listOFLoad6 = new ArrayList<>();
        List<Double> listOFLoad7 = new ArrayList<>();
        List<Double> listOFLoad8 = new ArrayList<>();
        List<Double> listOFLoad11 = new ArrayList<>();
        List<Double> listOFLoad14 = new ArrayList<>();
        List<Double> listOFLoad15 = new ArrayList<>();
        List<Double> listOFLoad17 = new ArrayList<>();
        List<Double> listOFLoad19 = new ArrayList<>();
        List<Double> listOFLoad20 = new ArrayList<>();
        List<Double> listOFLoad22 = new ArrayList<>();
        List<Double> listOFLoad23 = new ArrayList<>();
        List<Double> listOFLoad24 = new ArrayList<>();
        List<Double> listOFLoad25 = new ArrayList<>();
        List<Double> listOFLoad26 = new ArrayList<>();
        List<Double> listOFLoad27 = new ArrayList<>();
        List<Double> listOFLoad28 = new ArrayList<>();
        List<Double> listOFLoad30 = new ArrayList<>();
        List<Double> listOFLoad38 = new ArrayList<>();
        if ((Days.daysBetween(localDate, starts).getDays()) == 0) {
            for (int i = days; i < days + hourOfDay; i++) {
                ModuleLoad moduleLoad = moduleLoadService.selectModuleLoadById(i);
                System.out.println(moduleLoad);
                listOFLoad0.add(moduleLoad.getLoad0());
                listOFLoad2.add(moduleLoad.getLoad2());
                listOFLoad3.add(moduleLoad.getLoad3());
                listOFLoad6.add(moduleLoad.getLoad6());
                listOFLoad7.add(moduleLoad.getLoad7());
                listOFLoad8.add(moduleLoad.getLoad8());
                listOFLoad11.add(moduleLoad.getLoad11());
                listOFLoad14.add(moduleLoad.getLoad14());
                listOFLoad15.add(moduleLoad.getLoad15());
                listOFLoad17.add(moduleLoad.getLoad17());
                listOFLoad19.add(moduleLoad.getLoad19());
                listOFLoad20.add(moduleLoad.getLoad20());
                listOFLoad22.add(moduleLoad.getLoad22());
                listOFLoad23.add(moduleLoad.getLoad23());
                listOFLoad24.add(moduleLoad.getLoad24());
                listOFLoad25.add(moduleLoad.getLoad25());
                listOFLoad26.add(moduleLoad.getLoad26());
                listOFLoad27.add(moduleLoad.getLoad27());
                listOFLoad28.add(moduleLoad.getLoad28());
                listOFLoad30.add(moduleLoad.getLoad30());
                listOFLoad38.add(moduleLoad.getLoad38());
            }
        } else if ((Days.daysBetween(localDate, starts).getDays()) < 0) {
            for (int i = days; i < days + 24; i++) {
                ModuleLoad moduleLoad = moduleLoadService.selectModuleLoadById(i);
                listOFLoad0.add(moduleLoad.getLoad0());
                listOFLoad2.add(moduleLoad.getLoad2());
                listOFLoad3.add(moduleLoad.getLoad3());
                listOFLoad6.add(moduleLoad.getLoad6());
                listOFLoad7.add(moduleLoad.getLoad7());
                listOFLoad8.add(moduleLoad.getLoad8());
                listOFLoad11.add(moduleLoad.getLoad11());
                listOFLoad14.add(moduleLoad.getLoad14());
                listOFLoad15.add(moduleLoad.getLoad15());
                listOFLoad17.add(moduleLoad.getLoad17());
                listOFLoad19.add(moduleLoad.getLoad19());
                listOFLoad20.add(moduleLoad.getLoad20());
                listOFLoad22.add(moduleLoad.getLoad22());
                listOFLoad23.add(moduleLoad.getLoad23());
                listOFLoad24.add(moduleLoad.getLoad24());
                listOFLoad25.add(moduleLoad.getLoad25());
                listOFLoad26.add(moduleLoad.getLoad26());
                listOFLoad27.add(moduleLoad.getLoad27());
                listOFLoad28.add(moduleLoad.getLoad28());
                listOFLoad30.add(moduleLoad.getLoad30());
                listOFLoad38.add(moduleLoad.getLoad38());
            }
        } else if ((Days.daysBetween(localDate, starts).getDays()) > 0) {
        }

        doubles.add(listOFLoad0);
        doubles.add(listOFLoad2);
        doubles.add(listOFLoad3);
        doubles.add(listOFLoad6);
        doubles.add(listOFLoad7);
        doubles.add(listOFLoad8);
        doubles.add(listOFLoad11);
        doubles.add(listOFLoad14);
        doubles.add(listOFLoad15);
        doubles.add(listOFLoad17);
        doubles.add(listOFLoad19);
        doubles.add(listOFLoad20);
        doubles.add(listOFLoad22);
        doubles.add(listOFLoad23);
        doubles.add(listOFLoad24);
        doubles.add(listOFLoad25);
        doubles.add(listOFLoad26);
        doubles.add(listOFLoad27);
        doubles.add(listOFLoad28);
        doubles.add(listOFLoad30);
        doubles.add(listOFLoad38);

        return doubles;

    }

    //负荷点预测
    @PostMapping("/getDataOfLoad_point")
    public List<List> getDataOfLoad_point(@RequestBody Map<String, String> map) throws Exception {
        LocalDateTime localDateTime = new LocalDateTime();
//        int hourOfDay = localDateTime.getHourOfDay();
        List<List> list = new ArrayList<>();
        String[] split = map.get("time").split("T");
        String[] split_time = split[0].split("-");
        LocalDate localDate = new LocalDate();
        LocalDate history = localDate.minusDays(214);
        System.out.println(history);
        LocalDate starts = new LocalDate(Integer.valueOf(split_time[0]), Integer.valueOf(split_time[1]), Integer.valueOf(split_time[2]));
        int days = Days.daysBetween(history, starts).getDays();
        Random random = new Random();
        int number = random.nextInt(20);
        days -= number;
        days *= 24;
//        days += hourOfDay;
        float[] floats = new float[30720];
        int count = 0;
        for (int i = days; i < days + 96; i++) {
//            LoadEntity load = loadService.getById(i);
            SysLoad load = loadService.selectSysLoadById(i);
            float[] nums = load.getNums();
//            Double nums = load.getOT();
            for (int j = 0; j < nums.length; j++) {
                floats[count] = nums[j];
                count++;
            }
        }
        list = getDataOfLoadOfPoint(floats);
        return list;
    }

    public List<List> getDataOfLoadOfPoint(float[] data) throws Exception {
        List<List> list = new ArrayList<>();
        CloseableHttpClient httpClient = HttpClients.createDefault();

        // 构建JSON body
        StringBuilder sb = new StringBuilder("{\"data\":[");
        for (int i = 0; i < data.length; i++) {
            sb.append(data[i]);
            if (i < data.length - 1) sb.append(",");
        }
        sb.append("]}");

        String content_data = "";
        HttpPost httpPost = new HttpPost("http://127.0.0.1:5000/api/data2");
        httpPost.setEntity(new StringEntity(sb.toString(), "UTF-8"));
        httpPost.setHeader("Content-Type", "application/json");

        try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                HttpEntity entity = response.getEntity();
                if (entity != null) {
                    String content = EntityUtils.toString(entity);
                    content_data = content;
                }
            } else {
                System.out.println("Error: " + statusCode);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        List<Float> listOfNum = new ArrayList<>();
        List<Float> listOfNum1 = new ArrayList<>();
        List<Float> listOfNum2 = new ArrayList<>();
        List<Float> listOfNum3 = new ArrayList<>();

        System.out.println(content_data);

        // 解析JSON数组
        try {
            JSONArray jsonArray = new JSONArray(content_data);
            for (int i = 0; i < 96; i++) {
                String string = jsonArray.getString(i);
                listOfNum.add(Float.valueOf(string));
            }
            for (int i = 96; i < jsonArray.length(); i++) {
                String number = jsonArray.getString(i);
                if (i % 3 == 0) {
                    listOfNum1.add(Float.valueOf(number));
                } else if (i % 3 == 1) {
                    listOfNum2.add(Float.valueOf(number));
                } else if (i % 3 == 2) {
                    listOfNum3.add(Float.valueOf(number));
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
            System.out.println("解析 JSON 数组时发生错误: " + e.getMessage());
            return list; // 解析失败直接返回空list
        }

        if (!listOfNum.isEmpty()) {
            Float min = Collections.min(listOfNum);
            if (min < 0.0) {
                for (int i = 0; i < listOfNum.size(); i++) {
                    listOfNum.set(i, listOfNum.get(i) - min);
                }
            }
        }

        if (!listOfNum1.isEmpty()) {
            Float min1 = Collections.min(listOfNum1);
            if (min1 < 0.0) {
                for (int i = 0; i < listOfNum1.size(); i++) {
                    listOfNum1.set(i, listOfNum1.get(i) - min1);
                }
            }
        }

        if (!listOfNum2.isEmpty()) {
            Float min2 = Collections.min(listOfNum2);
            if (min2 < 0.0) {
                for (int i = 0; i < listOfNum2.size(); i++) {
                    listOfNum2.set(i, listOfNum2.get(i) - min2);
                }
            }
        }

        if (!listOfNum3.isEmpty()) {
            Float min3 = Collections.min(listOfNum3);
            if (min3 < 0.0) {
                for (int i = 0; i < listOfNum3.size(); i++) {
                    listOfNum3.set(i, listOfNum3.get(i) - min3);
                }
            }
        }

        list.add(listOfNum);
        list.add(listOfNum1);
        list.add(listOfNum2);
        list.add(listOfNum3);

        return list;
    }

    //负荷区间预测
    @PostMapping("/getDataOfLoad_Interval")
    public List<List> getDataOfLoad_Interval(@RequestBody Map<String, String> map) throws Exception {
        LocalDateTime localDateTime = new LocalDateTime();
//        int hourOfDay = localDateTime.getHourOfDay();
        List<List> list = new ArrayList<>();
        String[] split = map.get("time").split("T");
        String[] split_time = split[0].split("-");
        LocalDate localDate = new LocalDate();
        LocalDate history = localDate.minusDays(214);
        LocalDate starts = new LocalDate(Integer.valueOf(split_time[0]), Integer.valueOf(split_time[1]), Integer.valueOf(split_time[2]));
        int days = Days.daysBetween(history, starts).getDays();
        Random random = new Random();
        int number = random.nextInt(20);
        days -= number;
        days *= 24;
//        days += hourOfDay;
        float[] floats = new float[30720];
        int count = 0;
        for (int i = days; i < days + 96; i++) {
            SysLoad load = loadService.selectSysLoadById(i);
            float[] nums = load.getNums();
            for (int j = 0; j < nums.length; j++) {
                floats[count] = nums[j];
                count++;
            }
        }
        list = getDataOfLoadOfInterval(floats);
        System.out.println(list.get(0).size());
        return list;
    }

    public List<List> getDataOfLoadOfInterval(float[] data) throws Exception {
        List<List> list = new ArrayList<>();
        CloseableHttpClient httpClient = HttpClients.createDefault();
        URIBuilder uriBuilder = new URIBuilder("http://127.0.0.1:5000/api/data2");
//        for (int i = 0; i < data.length; i++) {
//            uriBuilder.setParameter("data" + i, String.valueOf(data[i]));
//        }
        // 您提供的 JSON 数组字符串
        String content_data = "";
        HttpGet httpGet = new HttpGet(uriBuilder.build());
        HttpPost httpPost = new HttpPost(uriBuilder.build());
        try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                HttpEntity entity = response.getEntity();
                if (entity != null) {
                    String content = EntityUtils.toString(entity);
                    content_data = content;
                    System.out.println("Python返回内容: [" + content_data + "]");
                }
            } else {
                System.out.println("Error: " + statusCode);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        List<Float> listOfNum = new ArrayList<>();
        List<Float> listOfNum1 = new ArrayList<>();
        List<Float> listOfNum2 = new ArrayList<>();
        List<Float> listOfNum3 = new ArrayList<>();
        List<Float> listOfNum4 = new ArrayList<>();
        // 尝试解析 JSON 数组
        try {
            JSONArray jsonArray = new JSONArray(content_data);
            System.out.println(jsonArray.length());
            // 遍历 JSON 数组
            for (int i = 0; i < 96; i++) {
                String string = jsonArray.getString(i);
                listOfNum.add(Float.valueOf(string));
            }
            for (int i = 96; i < jsonArray.length(); i++) {
                String number = jsonArray.getString(i);
                if (i % 3 == 0) {
                    listOfNum1.add(Float.valueOf(number));
                } else if (i % 3 == 1) {
                    listOfNum2.add(Float.valueOf(number));
                } else if (i % 3 == 2) {
                    listOfNum3.add(Float.valueOf(number));
                }
//                else if (i % 4 == 3) {
//                    listOfNum4.add(Float.valueOf(number));
//                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
            System.out.println("解析 JSON 数组时发生错误: " + e.getMessage());
        }
        Float min1 = Collections.min(listOfNum1);
        if (min1 < 0.0) {
            for (int i = 0; i < listOfNum1.size(); i++) {
                listOfNum1.set(i, listOfNum1.get(i) - min1);
            }
        }
        Float min2 = Collections.min(listOfNum2);
        if (min2 < 0.0) {
            for (int i = 0; i < listOfNum2.size(); i++) {
                listOfNum2.set(i, listOfNum2.get(i) - min2);
            }
        }
        Float min3 = Collections.min(listOfNum3);
        if (min3 <0.0) {
            for (int i = 0; i < listOfNum3.size(); i++) {
                listOfNum3.set(i, listOfNum3.get(i) - min3);
            }
        }
//        Float min4 = Collections.min(listOfNum4);
//        if (min4 <0.0) {
//            for (int i = 0; i < listOfNum4.size(); i++) {
//                listOfNum4.set(i, listOfNum4.get(i) - min4);
//            }
//        }
        float max = 0.0f;
        for (int i = 0; i < listOfNum1.size(); i++) {
            Float num1 = listOfNum1.get(i);
            Float num2 = listOfNum2.get(i);
            Float num3 = listOfNum3.get(i);
//            Float num4 = listOfNum4.get(i);
//            float arr[] = {num1, num2, num3, num4};
            float arr[] = {num1, num2, num3};
            quickSort(arr, 0, 2);
            listOfNum1.set(i, arr[2]);
            listOfNum2.set(i, arr[1]);
            listOfNum3.set(i, arr[0]);
        }
        list.add(listOfNum);
        list.add(listOfNum1);
        list.add(listOfNum2);
        list.add(listOfNum3);
//        list.add(listOfNum4);
        return list;
    }

    public void quickSort(float[] arr,int startIndex,int endIndex){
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
    public int partition(float[] arr,int startIndex,int endIndex) {
        float p=arr[startIndex];//基准元素(可取随机位置)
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
                float tmp=arr[l];
                arr[l]=arr[r];
                arr[r]=tmp;
            }
        }

        //交换基准元素和重合点的元素
        arr[startIndex]=arr[l];
        arr[l]=p;
        return l;
    }


}
