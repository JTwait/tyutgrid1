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
      <el-select v-model="value" placeholder="请选择">
        <el-option
          v-for="item in options"
          :key="item.value"
          :label="item.label"
          :value="item.label"
        >
        </el-option>
      </el-select>
      <el-button @click="onClick" style="font-size: 20px">优化调度</el-button>
      <el-button @click="onClick1" style="font-size: 20px">生成表格</el-button>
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
    <div id="element-form" v-if="isFormVisible" style="position: absolute">
      <div style="width: 730px; height: 37px; background-color: #299b48">
        <i
          class="el-icon-circle-close"
          style="font-size: 40px"
          @click="close"
        ></i>
      </div>
      <div id="box" style="width: 730px; height: 450px">
        <el-table ref="multipleTable" :data="tableData" height="440px" border>
          <el-table-column prop="time" label="time" width="120">
          </el-table-column>
          <el-table-column prop="load" label="load" width="120">
          </el-table-column>
          <el-table-column prop="grid" label="grid" width="120">
          </el-table-column>
          <el-table-column prop="wind" label="wind" width="120">
          </el-table-column>
          <el-table-column prop="pv" label="pv" width="120"> </el-table-column>
          <el-table-column prop="battery" label="battery" width="120">
          </el-table-column>
        </el-table>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from "echarts";
import { getOptimizeScheduling } from "@/api/pv";
export default {
  data() {
    return {
      value1: new Date(),
      isFormVisible: false, // 控制表单显示的状态
      form: [],
      tableData: [
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
        {
          time: null,
          load: null,
          grid: null,
          wind: null,
          pv: null,
          battery: null,
        },
      ],
      options: [
        {
          value: "选项1",
          label: "optimize_mix",
        },
        {
          value: "选项2",
          label: "optimize_pso",
        },
      ],
      value: "optimize_pso",
    };
  },
  methods: {
    onClick() {
      function generateTimeArray() {
        let times = [];
        let hours = 0;
        let minutes = 0;

        while (hours < 24) {
          for (minutes = 0; minutes <= 45; minutes += 15) {
            let time = `${hours.toString().padStart(2, "0")}:${minutes
              .toString()
              .padStart(2, "0")}`;
            times.push(time);
          }
          hours++;
          minutes = 0; // Reset minutes for the next hour
        }

        return times;
      }

      let timeArray = generateTimeArray();
      let timeArray1 = [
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
      ];

      var time = new Date();
      var hours = time.getHours();
      getOptimizeScheduling(this.value1, this.value).then((data) => {
        console.log(data);
        console.log(data.Load);

        switch (this.value) {
          case "optimize_mix":
            var data2 = data.Load;
            var data3 = data.grid;
            var data4 = data.wind;
            var data5 = data.pv;
            var data6 = data.battery;
            var myChart = echarts.init(document.getElementById("main"));
            var option;
            option = {
              legend: {
                data: ["load", "grid", "wind", "pv", "battery"],
                left: "center",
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
              xAxis: {
                type: "category",
                data: timeArray,
              },
              yAxis: {
                type: "value",
              },
              series: [
                {
                  name: "load",
                  data: data2,
                  type: "line",
                  smooth: true,
                },
                {
                  name: "grid",
                  data: data3,
                  type: "line",
                  smooth: true,
                },
                {
                  name: "wind",
                  data: data4,
                  type: "line",
                  smooth: true,
                },
                {
                  name: "pv",
                  data: data5,
                  type: "line",
                  smooth: true,
                },
                {
                  name: "battery",
                  data: data6,
                  type: "line",
                  smooth: true,
                },
              ],
            };
            option && myChart.setOption(option);
            break;
          case "optimize_pso":
            var data2 = data.Load;
            var data3 = data.grid;
            var data4 = data.wind;
            var data5 = data.pv;
            var data6 = data.diesel;
            var data7 = data.gas_turbine;
            var data8 = data.battery_charge;
            var data9 = data.battery_discharge;
            var myChart = echarts.init(document.getElementById("main"));
            var option;
            option = {
              legend: {
                data: ["load", "grid", "wind", "pv", "diesel", "gas_turbine", "battery_charge", "battery_discharge"],
                left: "center",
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
              xAxis: {
                type: "category",
                data: timeArray1,
              },
              yAxis: {
                type: "value",
              },
              series: [
                {
                  name: "load",
                  data: data2,
                  type: "line",
                  smooth: true,
                },
                {
                  name: "grid",
                  data: data3,
                  type: "line",
                  smooth: true,
                },
                {
                  name: "wind",
                  data: data4,
                  type: "line",
                  smooth: true,
                },
                {
                  name: "pv",
                  data: data5,
                  type: "line",
                  smooth: true,
                },
                {
                  name: "diesel",
                  data: data6,
                  type: "line",
                  smooth: true,
                },
                {
                  name: "gas_turbine",
                  data: data7,
                  type: "line",
                  smooth: true,
                },
                {
                  name: "battery_charge",
                  data: data8,
                  type: "line",
                  smooth: true,
                },
                {
                  name: "battery_discharge",
                  data: data9,
                  type: "line",
                  smooth: true,
                },
              ],
            };
            option && myChart.setOption(option);
            break;
        }
      });
    },
    onClick1() {
      function generateTimeArray() {
        let times = [];
        let hours = 0;
        let minutes = 0;

        while (hours < 24) {
          for (minutes = 0; minutes <= 45; minutes += 15) {
            let time = `${hours.toString().padStart(2, "0")}:${minutes
              .toString()
              .padStart(2, "0")}`;
            times.push(time);
          }
          hours++;
          minutes = 0; // Reset minutes for the next hour
        }

        return times;
      }

      let timeArray = generateTimeArray();
      console.log(timeArray);
      getOptimizeScheduling(this.value1).then((data) => {
        console.log(data);
        var count = 0;
        var data1 = [];
        var data2 = [];
        var data3 = [];
        var data4 = [];
        var data5 = [];
        var data6 = [];
        data[0].forEach((element) => {
          data1[count] = element;
          count++;
        });
        count = 0;
        data[1].forEach((element) => {
          data2[count] = element;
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
        count = 0;
        data[4].forEach((element) => {
          data5[count] = element;
          count++;
        });
        count = 0;
        data[5].forEach((element) => {
          data6[count] = element;
          count++;
        });

        for (var i = 0; i < 96; i++) {
          this.tableData[i].time = timeArray[i];
          this.tableData[i].load = data2[i];
          this.tableData[i].grid = data3[i];
          this.tableData[i].wind = data4[i];
          this.tableData[i].pv = data5[i];
          this.tableData[i].battery = data6[i];
        }
      });

      this.isFormVisible = !this.isFormVisible;
    },
    close() {
      this.isFormVisible = !this.isFormVisible;
    },
  },
};
</script>

<style>
/* 给 form 表单添加样式 */
#element-form {
  position: relative; /* 确保可以有 z-index */
  z-index: 150; /* 设置一个更高的 z-index 值 */
  width: 730px; /* 根据需要调整宽度 */
  height: 487px; /* 根据需要调整高度 */
  background-color: #ffffff; /* 背景颜色 */
  box-sizing: border-box; /* 确保 padding 不会影响宽度和高度 */
  /* margin: 100px 0 0 500px; */
  margin: -750px 0 0 500px;
}
.el-form {
  width: 100%; /* 让表单宽度充满容器 */
  max-width: 500px; /* 设置表单的最大宽度，防止在大屏幕上过宽 */
}
.el-form-item label {
  color: #ffffff; /* 这里设置你想要的颜色 */
}
.el-icon-circle-close {
  position: absolute;
  right: 0; /* 将图标的右侧边缘对齐到包含元素的右侧边缘 */
  top: 0; /* 如果需要，可以调整顶部位置 */
}
#box {
  width: 730px;
  height: 450px;
  border: 5px solid #299b48; /* 设置边框 */
}
</style>
