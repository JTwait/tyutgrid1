<template>
  <div>
    <div class="block">
      <span class="demonstration"></span>
      <el-date-picker
        v-model="value1"
        type="date"
        placeholder="选择日期"
        style="font-size: 20px"
      >
      </el-date-picker>
      <el-button @click="onClick" style="font-size: 20px">优化调度</el-button>
    </div>
    <div
      id="main"
      style="
        width: 1750px;
        height: 900px;
        background-color: #f0f0f0;
        display: flex;
        justify-content: center;
        align-items: center;
      "
    ></div>
  </div>
</template>

<script>
/* eslint-disable */
import * as echarts from "echarts";
import { PowerGenerationPlan } from "@/api/pv";
export default {
  data() {
    return {
      value1: new Date(),
    };
  },
  methods: {
    onClick() {
      var time = new Date();
      var hours = time.getHours();
      PowerGenerationPlan(this.value1).then((data) => {
        console.log(data);
        if (data[0].length === 0) {
          alert("暂无数据！！！");
        }
        var count = 0;
        var data1 = [];
        var data2 = [];
        var data3 = [];
        var data4 = [];
        data[0].forEach((element) => {
          data1[count] = element;
          count++;
        });
        count = 0;
        data[1].forEach((element) => {
          data2[count] = element * -1;
          count++;
        });
        count = 0;
        data[2].forEach((element) => {
          data3[count] = element;
          count++;
        });
        count = 0;
        data[3].forEach((element) => {
          data4[count] = element;
          count++;
        });
        var emphasisStyle = {
          itemStyle: {
            shadowBlur: 10,
            shadowColor: "rgba(0,0,0,0.3)",
          },
        };
        var myChart = echarts.init(document.getElementById("main"));
        var option;
        option = {
          legend: {
            data: ["负荷", "光伏", "风电", "储能设备", "交换功率", "微燃机"],
            left: "10%",
            itemWidth: 40, // 设置图例项的宽度
            itemHeight: 30, // 设置图例项的高度
            formatter: function (name) {
              return name; // 可以在这里添加换行符'\n'来实现多行显示
            },
            textStyle: {
              fontSize: 20, // 设置图例文本的字体大小
              color: "black", // 设置图例文本的颜色
              fontFamily: "Arial", // 设置图例文本的字体族
            },
          },
          // brush: {
          //   toolbox: ["rect", "polygon", "lineX", "lineY", "keep", "clear"],
          //   xAxisIndex: 0,
          // },
          toolbox: {
            feature: {
              magicType: {
                type: ["stack"],
              },
              dataView: {},
            },
          },
          tooltip: {},
          xAxis: {
            data: [
              "0:00",
              "1:00",
              "2:00",
              "3:00",
              "4:00",
              "5:00",
              "6:00",
              "7:00",
              "8:00",
              "9:00",
              "10:00",
              "11:00",
              "12:00",
              "13:00",
              "14:00",
              "15:00",
              "16:00",
              "17:00",
              "18:00",
              "19:00",
              "20:00",
              "21:00",
              "22:00",
              "23:00",
            ],
            name: "时间",
            axisLine: { onZero: true },
            splitLine: { show: false },
            splitArea: { show: false },
            axisLabel: {
              fontSize: 16, // 设置 x 轴标签的字体大小为 16 像素
            },
          },
          yAxis: {},
          grid: {
            bottom: 100,
          },
          series: [
            {
              name: "负荷",
              type: "bar",
              stack: "one",
              emphasis: emphasisStyle,
              data: [
                -867.9617466, -762.9018079, -737.9222973, -603.8127313,
                -515.0142642, -470.1550148, -463.7177392, -490.8483922,
                -598.7402055, -673.428494, -767.1263642, -842.1470646,
                -920.215036, -948.1531574, -872.7135532, -813.0918398,
                -743.2646417, -748.5407179, -789.9183578, -964.0429718,
                -1065.731574, -1045.394126, -1023.99663, -998.7536841,
              ],
            },
            {
              name: "光伏",
              type: "bar",
              stack: "one",
              emphasis: emphasisStyle,
              data: [
                2.245545973, 2.196833195, 2.196833195, 2.221189584, 2.196833195,
                2.196833195, 2.221189584, 2.221189584, 2.142604966, 63.81423016,
                242.9368327, 416.0884777, 542.06265, 601.2373731, 619.1105288,
                581.3016274, 440.2461556, 318.6125797, 120.8848976, 9.697383277,
                2.343897814, 2.360444168, 2.32735146, 2.278021158,
              ],
            },
            {
              name: "风电",
              type: "bar",
              stack: "one",
              emphasis: emphasisStyle,
              data: [
                294.2730625, 211.9613377, 146.2991535, 103.3902112, 105.2796013,
                96.54447092, 41.5998443, 36.54354275, 20.01828968, 3.495959376,
                0, 0.10768157, 7.671404915, 28.60683042, 108.4696708,
                175.054422, 170.7517737, 160.3434354, 178.4360541, 408.4207062,
                434.7750963, 357.8913144, 226.667315, 242.4991627,
              ],
            },
            {
              name: "储能设备",
              type: "bar",
              stack: "one",
              emphasis: emphasisStyle,
              data: [
                0, 0, 0, 0, -36, -169.08, 0, 0, 0, 204.288, 0, -180, 60, -115.2,
                231.096, 0, 0, -156, 0, 0, 156, 0, 0, 0,
              ],
            },
            {
              name: "交换功率",
              type: "bar",
              stack: "one",
              emphasis: emphasisStyle,
              data: [
                79.91127536, 67.79265665, 86.89444794, 56.66946779, 189.5868493,
                315.3539067, 105.2251367, 33.9709148, 58.46656574, -146.304677,
                114.9370805, 341.4411014, -172.631764, 0, -522.4311562,
                -379.0975429, -285.8460327, -56.94715998, -35, 0, -92.33807034,
                120, 215.8892186, 202.4446376,
              ],
            },
            {
              name: "微燃机",
              type: "bar",
              stack: "one",
              emphasis: emphasisStyle,
              data: [
                491.5318627, 480.9509804, 502.5318627, 441.5318627, 253.9509804,
                225.1398039, 314.6715686, 418.1127451, 518.1127451, 548.1349814,
                409.252451, 264.5098039, 483.1127451, 433.5089538, 436.4685098,
                435.8333333, 418.1127451, 482.5318627, 525.5974062, 545.9248824,
                564.9506505, 565.1423677, 579.1127451, 551.5318627, 491.5318627,
                480.9509804, 502.5318627, 441.5318627, 253.9509804, 225.1398039,
                314.6715686, 418.1127451, 518.1127451, 548.1349814, 409.252451,
                264.5098039, 483.1127451, 433.5089538, 436.4685098, 435.8333333,
                418.1127451, 482.5318627, 525.5974062, 545.9248824, 564.9506505,
                565.1423677, 579.1127451, 551.5318627,
              ],
            },
          ],
        };
        option && myChart.setOption(option);
      });
    },
  },
};
</script>

<style></style>
