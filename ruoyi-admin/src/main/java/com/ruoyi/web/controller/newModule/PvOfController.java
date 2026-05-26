package com.ruoyi.web.controller.newModule;

import ai.onnxruntime.OnnxTensor;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtException;
import ai.onnxruntime.OrtSession;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.newModule.domain.*;
import com.ruoyi.newModule.service.*;
import org.joda.time.Days;
import org.joda.time.LocalDate;
import org.joda.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.nio.FloatBuffer;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

@RestController
public class PvOfController {

    int numm = 332;

    @Autowired
    private IPv11Service pv11Service;

    @Autowired
    private IPv21Service pv21Service;

    @Autowired
    private IPv31Service pv31Service;

    @Autowired
    private ISysReli1Service sysReli1Service;

    @Autowired
    private IPv1Service pv1Service;

    @Autowired
    private IPv2Service pv2Service;

    @Autowired
    private IPv3Service pv3Service;

    @Autowired
    private IModuleLoadService moduleLoadService;

    @Autowired
    private IWind1Service wind1Service;

    @Autowired
    private IWind2Service wind2Service;

    //光伏数据展示
    @PostMapping("/getDataOfPV")
    public List<List> getWillDataOfPv(@RequestBody Map<String, String> map) throws OrtException {

        List<List> doubles = new ArrayList<>();
        List<Double> listOFPv1 = new ArrayList<>();
        List<Double> listOFPv2 = new ArrayList<>();
        List<Double> listOFPv3 = new ArrayList<>();
        String[] split = map.get("time").split("T");
        String[] split_time = split[0].split("-");
        LocalDate localDate = new LocalDate();
        int hourOfDay = new LocalDateTime().getHourOfDay();
        LocalDate history = localDate.minusDays(numm);
        LocalDate starts = new LocalDate(Integer.valueOf(split_time[0]), Integer.valueOf(split_time[1]), Integer.valueOf(split_time[2]));
        int days = Days.daysBetween(history, starts).getDays();
//        if (days > 60) {
//            Random random = new Random();
//            int number = random.nextInt(50);
//            days -= number;
//        }
        if (days < 0) {
            days = Days.daysBetween(starts, history).getDays();
            while (days > this.numm) {
                days = days - this.numm;
            }
        }
        days *= 24;
        if ((Days.daysBetween(localDate, starts).getDays() + 1) == 0) {
            for (int i = days; i < days + hourOfDay; i++) {
                Pv11 pv1 = pv11Service.selectPv11ById(i);
                Pv21 pv2 = pv21Service.selectPv21ById(i);
                Pv31 pv3 = pv31Service.selectPv31ById(i);
                listOFPv1.add(pv1.getNumber());
                listOFPv2.add(pv2.getNumber());
                listOFPv3.add(pv3.getNumber());
            }
        } else if ((Days.daysBetween(localDate, starts).getDays() + 1) < 0) {
            for (int i = days; i < days + 24; i++) {
                Pv11 pv1 = pv11Service.selectPv11ById(i);
                listOFPv1.add(pv1.getNumber());
                Pv21 pv2 = pv21Service.selectPv21ById(i);
                listOFPv2.add(pv2.getNumber());
                Pv31 pv3 = pv31Service.selectPv31ById(i);
                listOFPv3.add(pv3.getNumber());
            }
        } else if ((Days.daysBetween(localDate, starts).getDays() + 1) > 0) {

        }

        doubles.add(listOFPv1);
        doubles.add(listOFPv2);
        doubles.add(listOFPv3);

        return doubles;
    }

    @GetMapping("/listOfR")
    public R list3() {

        SysReli1 sysReli1 = new SysReli1();
        List<SysReli1> list = sysReli1Service.selectSysReli1List(sysReli1);

        return R.ok(list);
    }

    //光伏点预测
    @PostMapping("/getDataOfPV_point")
    public List<List> getDataOfPV_point(@RequestBody Map<String, String> map) throws OrtException {
        System.out.println(map);
        LocalDateTime localDateTime = new LocalDateTime();
        int hourOfDay = localDateTime.getHourOfDay();
        List<List> list = new ArrayList<>();
        List<Double> listOfPV11 = new ArrayList<>();
        List<Double> listOfPV22 = new ArrayList<>();
        List<Double> listOfPV33 = new ArrayList<>();
        String[] split = map.get("time").split("T");
        String[] split_time = split[0].split("-");
        LocalDate localDate = new LocalDate();
        LocalDate history = localDate.minusDays(numm);
        LocalDate starts = new LocalDate(Integer.valueOf(split_time[0]), Integer.valueOf(split_time[1]), Integer.valueOf(split_time[2]));
        int days = Days.daysBetween(history, starts).getDays();
//        Random random = new Random();
//        int number = random.nextInt(20);
//        days -= number;
        days *= 24;
        days += hourOfDay;
        days -= 24;
        System.out.println("days = " + days);
        String name = map.get("name");
        double[] data = new double[24];
        int count = 0;
        switch (name) {
            case "PV 1":
                count = 0;
                for (int i = days; i < days + 24; i++) {
                    Pv1 pv1 = pv1Service.selectPv1ById(i);
                    System.out.println(pv1);
                    data[count] = pv1.getNumber();
                    listOfPV11.add(pv1.getNumber());
                    count++;
                }
                for (int i = 0; i < data.length; i++) {
                    System.out.println(data[i]);
                }
                list = getWillDataOfPvss(data);
                list.add(listOfPV11);
                break;
            case "PV 2":
                count = 0;
                for (int i = days; i < days + 24; i++) {
                    Pv2 pv2 = pv2Service.selectPv2ById(i);
                    data[count] = pv2.getNumber();
                    listOfPV22.add(pv2.getNumber());
                    count++;
                }
                list = getWillDataOfPvss(data);
                list.add(listOfPV22);
                break;
            case "PV 3":
                count = 0;
                for (int i = days; i < days + 24; i++) {
                    Pv3 pv3 = pv3Service.selectPv3ById(i);
                    data[count] = pv3.getNumber();
                    listOfPV33.add(pv3.getNumber());
                    count++;
                }
                list = getWillDataOfPvss(data);
                list.add(listOfPV33);
                break;
            default:
                break;
        }


        return list;
    }


    //调用onnx文件进行光伏区间预测
    public List<List> getWillDataOfPvss(double[] data) throws OrtException {

        ArrayList<List> list = new ArrayList<>();
        ArrayList<Double> listofpv0 = new ArrayList<>();
        ArrayList<Double> listofpv1 = new ArrayList<>();
        ArrayList<Double> listofpv2 = new ArrayList<>();
        ArrayList<Double> listofpv3 = new ArrayList<>();
        ArrayList<Double> listofpv4 = new ArrayList<>();
        ArrayList<Double> listofpv5 = new ArrayList<>();

        Path modelPath = Paths.get("mdn_lstm(PV).onnx");
        OrtEnvironment env = OrtEnvironment.getEnvironment();
        OrtSession session = env.createSession(modelPath.toString());
        float[] inputData = new float[24];
        for (int i = 0; i < inputData.length; i++) {
            inputData[i] = (float) data[i];
        }

        FloatBuffer inputBuffer = FloatBuffer.wrap(inputData);
        OnnxTensor inputTensor = OnnxTensor.createTensor(env, inputBuffer, new long[]{1, 24});
        String inputName = session.getInputNames().iterator().next();
        OrtSession.Result output = session.run(Collections.singletonMap(inputName, inputTensor));
        //区间数组
        float[][] pv0 = (float[][]) output.get(0).getValue();
        float[][] pv1 = (float[][]) output.get(1).getValue();
        float[][] pv2 = (float[][]) output.get(2).getValue();
        float[][] pv3 = (float[][]) output.get(3).getValue();
        float[][] pv4 = (float[][]) output.get(4).getValue();
        float[][] pv5 = (float[][]) output.get(5).getValue();

        int count = 0;
        for (int i = 0; i < pv0.length; i++) {
            for (int j = 0; j < pv0[i].length; j++) {
                count++;
                listofpv0.add((double) pv0[i][j]);
            }
        }

        count = 0;
        for (int i = 0; i < pv1.length; i++) {
            for (int j = 0; j < pv1[i].length; j++) {
                count++;
                listofpv1.add((double) pv1[i][j]);
            }
        }
        count = 0;
        for (int i = 0; i < pv2.length; i++) {
            for (int j = 0; j < pv2[i].length; j++) {
                count++;
                listofpv2.add((double) pv2[i][j]);
            }
        }
        count = 0;
        for (int i = 0; i < pv3.length; i++) {
            for (int j = 0; j < pv3[i].length; j++) {
                count++;
                listofpv3.add((double) pv3[i][j]);
            }
        }
        count = 0;
        for (int i = 0; i < pv4.length; i++) {
            for (int j = 0; j < pv4[i].length; j++) {
                count++;
                listofpv4.add((double) pv4[i][j]);
            }
        }
        count = 0;
        for (int i = 0; i < pv5.length; i++) {
            for (int j = 0; j < pv5[i].length; j++) {
                count++;
                listofpv5.add((double) pv5[i][j]);
            }
        }
        list.add(listofpv0);
        list.add(listofpv1);
        list.add(listofpv2);
        list.add(listofpv3);
        list.add(listofpv4);
        list.add(listofpv5);

        float min = 1.75f;
        float max = 2.15f;
        Random random = new Random();

        List<Double> list1 = new ArrayList<>();
        for (int i = 0; i < listofpv0.size(); i++) {
//            list1.add((listofpv2.get(i) + listofpv5.get(i)) / (min + (max - min) * random.nextFloat()));
            list1.add((listofpv2.get(i) + listofpv5.get(i)) / 1.95f);
        }
        list.add(list1);

        return list;
    }

    @PostMapping("/getDataOfPVvvvvvv")
    public List<List> getDataOfPVvvvvvv(@RequestBody Map<String, String> map) throws OrtException {
        LocalDateTime localDateTime = new LocalDateTime();
        int hourOfDay = localDateTime.getHourOfDay();
        List<List> list = new ArrayList<>();
        List<Double> listOfPV11 = new ArrayList<>();
        List<Double> listOfPV22 = new ArrayList<>();
        List<Double> listOfPV33 = new ArrayList<>();
        LocalDate localDate = new LocalDate();
        LocalDate localDate1 = new LocalDate(2025, 2,1);
        int days = Days.daysBetween(localDate1, localDate).getDays();
        days *= 24;
//        days += 1;
        days += hourOfDay;
        System.out.println(days);
        String name = map.get("name");
        double[] data = new double[24];
        int count = 0;
        switch (name) {
            case "PV 1":
                count = 0;
                for (int i = days; i < days + 24; i++) {
                    Pv1 pv1 = pv1Service.selectPv1ById(i);
                    data[count] = pv1.getNumber();
                    count++;
                }
                list = getWillDataOfPvss(data);
                break;
            case "PV 2":
                count = 0;
                for (int i = days; i < days + 24; i++) {
                    Pv2 pv2 = pv2Service.selectPv2ById(i);
                    data[count] = pv2.getNumber();
                    count++;
                }
                list = getWillDataOfPvss(data);
                break;
            case "PV 3":
                count = 0;
                for (int i = days; i < days + 24; i++) {
                    Pv3 pv3 = pv3Service.selectPv3ById(1);
                    data[count] = pv3.getNumber();
                    count++;
                }
                list = getWillDataOfPvss(data);
                break;
            default:
                break;
        }
//        switch (name) {
//            case "PV 1":
//                count = 0;
//                for (int i = days + 24; i < days + 48; i++) {
//                    Pv1Entity pv1 = pv1Service.getById(i);
//                    listOfPV11.add(pv1.getNumber());
//                }
//                break;
//            case "PV 2":
//                count = 0;
//                for (int i = days + 24; i < days + 48; i++) {
//                    Pv2Entity pv2 = pv2Service.getById(i);
//                    listOfPV11.add(pv2.getNumber());
//                }
//                break;
//            case "PV 3":
//                count = 0;
//                for (int i = days + 24; i < days + 48; i++) {
//                    Pv3Entity pv3 = pv3Service.getById(i);
//                    listOfPV11.add(pv3.getNumber());
//                }
//                break;
//            default:
//                break;
//        }
//        list.add(listOfPV11);

        return list;
    }


    @PostMapping("/PowerGenerationPlan")
    public List<List> PowerGenerationPlan(@RequestBody Map<String, String> map) {

        List<List> list = new ArrayList<>();
        List<Double> listOfThermal = new ArrayList<>();
        List<Double> listOfLoad = new ArrayList<>();
        List<Double> listOfPv = new ArrayList<>();
        List<Double> listOfWind = new ArrayList<>();
        String[] split = map.get("time").split("T");
        String[] split_time = split[0].split("-");
        LocalDate localDate = new LocalDate();
        int hourOfDay = new LocalDateTime().getHourOfDay();
        LocalDate history = localDate.minusDays(numm);
        LocalDate starts = new LocalDate(Integer.valueOf(split_time[0]), Integer.valueOf(split_time[1]), Integer.valueOf(split_time[2]));
        int days = Days.daysBetween(history, starts).getDays();
        if (days > 60) {
            Random random = new Random();
            int number = random.nextInt(50);
            days -= number;
        }
        if (days < 0) {
            days = Days.daysBetween(starts, history).getDays();
            while (days > this.numm) {
                days = days - this.numm;
            }
        }
        days *= 24;
        days += hourOfDay;

        for (int i = days; i < days + 24; i++) {
            ModuleLoad moduleLoad = moduleLoadService.selectModuleLoadById(i);
            Pv11 pv1 = pv11Service.selectPv11ById(i);
            Pv21 pv2 = pv21Service.selectPv21ById(i);
            Pv31 pv3 = pv31Service.selectPv31ById(i);
            Wind1 wind1 = wind1Service.selectWind1ById(i);
            Wind2 wind2 = wind2Service.selectWind2ById(i);
            double Wind = wind1.getNumber() + wind2.getNumber();
            double PV = pv1.getNumber() + pv2.getNumber() + pv3.getNumber();
            double Load = (moduleLoad.getLoad0() + moduleLoad.getLoad2() + moduleLoad.getLoad3() + moduleLoad.getLoad6() + moduleLoad.getLoad7() + moduleLoad.getLoad8() + moduleLoad.getLoad11() + moduleLoad.getLoad14() + moduleLoad.getLoad15() + moduleLoad.getLoad17() + moduleLoad.getLoad19() + moduleLoad.getLoad20() + moduleLoad.getLoad22() + moduleLoad.getLoad23() + moduleLoad.getLoad24() + moduleLoad.getLoad25() + moduleLoad.getLoad26() + moduleLoad.getLoad27() + moduleLoad.getLoad28() + moduleLoad.getLoad30() + moduleLoad.getLoad38()) * 100;
            double ThermalPower = Load - PV - wind1.getNumber() - wind2.getNumber();
            listOfThermal.add(ThermalPower);
            listOfLoad.add(Load);
            listOfPv.add(PV);
            listOfWind.add(Wind);
        }

        list.add(listOfThermal);
        list.add(listOfLoad);
        list.add(listOfPv);
        list.add(listOfWind);

        return list;


    }


}
