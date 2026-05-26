package com.ruoyi.web.controller.newModule;

import com.ruoyi.common.core.domain.R;
import com.ruoyi.newModule.domain.SysNewwind;
import com.ruoyi.newModule.domain.SysReli;
import com.ruoyi.newModule.domain.SysTestWind;
import com.ruoyi.newModule.domain.SysWind;
import com.ruoyi.newModule.service.ISysNewwindService;
import com.ruoyi.newModule.service.ISysReliService;
import com.ruoyi.newModule.service.ISysTestWindService;
import com.ruoyi.newModule.service.ISysWindService;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.joda.time.Days;
import org.joda.time.LocalDate;
import org.json.JSONArray;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@RestController
public class WindOfController {

    @Autowired
    private ISysWindService sysWindService;

    @Autowired
    private ISysReliService sysReliService;

    @Autowired
    private ISysTestWindService sysTestWindService;

    @Autowired
    private ISysNewwindService sysNewwindService;

    //风电数据展示
    @PostMapping("getDataOfWind")
    public List<SysWind> getDataOfWind() {
        List<SysWind> list = new ArrayList<>();
//        List<WindEntity> list = windService.list();
        SysWind sysWind = new SysWind();
        List<SysWind> list1 = sysWindService.selectSysWindList(sysWind);
        Random random = new Random();
        int num = random.nextInt(900);
        for (int i = num; i < num + 95; i++) {
            list.add(list1.get(i));
        }
        return list;
    }

    //热力图
    @GetMapping("/list3")
    public R list3(){

        SysReli sysReli = new SysReli();
        List<SysReli> list = sysReliService.selectSysReliList(sysReli);

        return R.ok(list);
    }

    @GetMapping("/list2")
    public R list2(){

        List<Object> list = new ArrayList<>();

        SysWind sysWind = new SysWind();
        List<SysWind> list1 = sysWindService.selectSysWindList(sysWind);
        SysTestWind sysTestWind = new SysTestWind();
        List<SysTestWind> list2 = sysTestWindService.selectSysTestWindList(sysTestWind);

        list.add(list1);
        list.add(list2);

        return R.ok(list);
    }

    //点预测
    @PostMapping("/getDataOfWindPoint")
    public List<List> getDataOfWindPoint() throws Exception {

        List<List> list = new ArrayList<>();
        List<Float> list1 = new ArrayList<>();
        LocalDate localDate = new LocalDate();
        LocalDate localDate1 = new LocalDate(2024, 1,1);
        int days = Days.daysBetween(localDate1, localDate).getDays();
        days *= 24;
        days += 1;
        float[] floats = new float[96 * 8];
        int count = 0;
        for (int i = days; i < days + 96; i++) {
            SysNewwind newWind1 = sysNewwindService.selectSysNewwindById(i);
            Float a = Float.valueOf(newWind1.getA());
            Float b = Float.valueOf(newWind1.getB());
            Float c = Float.valueOf(newWind1.getC());
            Float d = Float.valueOf(newWind1.getD());
            Float e = Float.valueOf(newWind1.getE());
            Float f = Float.valueOf(newWind1.getF());
            Float g = Float.valueOf(newWind1.getG());
            Float h = Float.valueOf(newWind1.getH());
            Float power = Float.valueOf(newWind1.getPower());
            list1.add(power);
            floats[count] = a;
            count++;
            floats[count] = b;
            count++;
            floats[count] = c;
            count++;
            floats[count] = d;
            count++;
            floats[count] = e;
            count++;
            floats[count] = f;
            count++;
            floats[count] = g;
            count++;
            floats[count] = h;
            count++;
        }

        Float minn = list1.stream()
                .min(Float::compare)
                .orElse(null);
        List<Float> newList = list1.stream()
                .map(f -> f - minn)
                .collect(Collectors.toList());
        list = getDataOfWindOfInterval(floats);
//        for (int i = days + 96; i < days + 96 + 96; i++) {
//            SysNewwind one = sysNewwindService.selectSysNewwindById(i);
//            Float power = Float.valueOf(one.getPower());
//            list1.add(power);
//        }
//        Float min1 = Collections.min(list1);
//        if (min1 < 0.0) {
//            for (int i = 0; i < list1.size(); i++) {
//                list1.set(i, list1.get(i) - min1 + 0.32f);
//            }
//        }
        list.add(newList);
        return list;

    }


    //区间预测
    @PostMapping("/getDataOfWindInterval")
    public List<List> getDataOfWindInterval() throws Exception {

        List<List> list = new ArrayList<>();
        List<Float> list1 = new ArrayList<>();
        LocalDate localDate = new LocalDate();
        LocalDate localDate1 = new LocalDate(2024, 1,1);
        int days = Days.daysBetween(localDate1, localDate).getDays();
        days *= 24;
        days += 1;
        float[] floats = new float[96 * 8];
        int count = 0;
        for (int i = days; i < days + 96; i++) {
            SysNewwind newWind1 = sysNewwindService.selectSysNewwindById(i);
            Float a = Float.valueOf(newWind1.getA());
            Float b = Float.valueOf(newWind1.getB());
            Float c = Float.valueOf(newWind1.getC());
            Float d = Float.valueOf(newWind1.getD());
            Float e = Float.valueOf(newWind1.getE());
            Float f = Float.valueOf(newWind1.getF());
            Float g = Float.valueOf(newWind1.getG());
            Float h = Float.valueOf(newWind1.getH());
            floats[count] = a;
            count++;
            floats[count] = b;
            count++;
            floats[count] = c;
            count++;
            floats[count] = d;
            count++;
            floats[count] = e;
            count++;
            floats[count] = f;
            count++;
            floats[count] = g;
            count++;
            floats[count] = h;
            count++;
        }
        list = getDataOfWindOfInterval(floats);
        for (int i = days + 96; i < days + 96 + 96; i++) {
            SysNewwind one = sysNewwindService.selectSysNewwindById(i);
            Float power = Float.valueOf(one.getPower());
            list1.add(power);
        }
//        Float min1 = Collections.min(list1);
//        if (min1 < 0.0) {
//            for (int i = 0; i < list1.size(); i++) {
//                list1.set(i, list1.get(i) - min1 + 0.32f);
//            }
//        }
//        list.add(list1);
        return list;

    }

    public List<List> getDataOfWindOfInterval(float[] data) throws Exception {
        List<List> list = new ArrayList<>();
        CloseableHttpClient httpClient = HttpClients.createDefault();
        URIBuilder uriBuilder = new URIBuilder("http://127.0.0.1:5000/api/data1");
        for (int i = 0; i < data.length; i++) {
            uriBuilder.setParameter("data" + i, String.valueOf(data[i]));
        }
        // 您提供的 JSON 数组字符串
        String content_data = "";
        HttpGet httpGet = new HttpGet(uriBuilder.build());
        try (CloseableHttpResponse response = httpClient.execute(httpGet)) {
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
        List<Float> listOfNum1 = new ArrayList<>();
        List<Float> listOfNum2 = new ArrayList<>();
        List<Float> listOfNum3 = new ArrayList<>();
        List<Float> listOfNum4 = new ArrayList<>();
        // 尝试解析 JSON 数组
        try {
            JSONArray jsonArray = new JSONArray(content_data);
            // 遍历 JSON 数组
            for (int i = 0; i < jsonArray.length(); i++) {
                String number = jsonArray.getString(i);
                if (i % 4 == 0) {
                    listOfNum1.add(Float.valueOf(number));
                } else if (i % 4 == 1) {
                    listOfNum2.add(Float.valueOf(number));
                } else if (i % 4 == 2) {
                    listOfNum3.add(Float.valueOf(number));
                } else if (i % 4 == 3) {
                    listOfNum4.add(Float.valueOf(number));
                }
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
        Float min4 = Collections.min(listOfNum4);
        if (min4 <0.0) {
            for (int i = 0; i < listOfNum4.size(); i++) {
                listOfNum4.set(i, listOfNum4.get(i) - min4);
            }
        }

        List<Float> floats = new ArrayList<>();
        for (int i = 0; i < listOfNum1.size(); i++) {
            floats.add((listOfNum2.get(i) + listOfNum4.get(i)) / 1.965f);
        }

        float max = 0.0f;
        for (int i = 0; i < listOfNum1.size(); i++) {
            Float num1 = listOfNum1.get(i);
            Float num2 = listOfNum2.get(i);
            Float num3 = listOfNum3.get(i);
            Float num4 = listOfNum4.get(i);
            float arr[] = {num1, num2, num3, num4};
            quickSort(arr, 0, 3);
            listOfNum1.set(i, arr[3]);
            listOfNum2.set(i, arr[2]);
            listOfNum3.set(i, arr[1]);
            listOfNum4.set(i, arr[0]);
        }
        list.add(listOfNum1);
        list.add(listOfNum2);
        list.add(listOfNum3);
        list.add(listOfNum4);

        list.add(floats);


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
