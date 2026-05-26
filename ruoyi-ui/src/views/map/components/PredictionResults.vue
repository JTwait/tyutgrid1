<template>
  <div class="all">
    <div class="date">
      <el-date-picker
        v-model="value1"
        type="date"
        value-format="yyyy-MM-dd"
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
      <el-button @click="onClick" style="font-size: 20px">预测</el-button>
    </div>
    <div class="table">
      <el-table :data="tableData" style="width: 100%">
        <el-table-column prop="name" label="站" width="180"> </el-table-column>
        <el-table-column prop="A" label="0时" width="180"> </el-table-column>
        <el-table-column prop="B" label="1时" width="180"> </el-table-column>
        <el-table-column prop="C" label="2时" width="180"> </el-table-column>
        <el-table-column prop="D" label="3时" width="180"> </el-table-column>
        <el-table-column prop="E" label="4时" width="180"> </el-table-column>
        <el-table-column prop="F" label="5时" width="180"> </el-table-column>
        <el-table-column prop="G" label="6时" width="180"> </el-table-column>
        <el-table-column prop="H" label="7时" width="180"> </el-table-column>
        <el-table-column prop="I" label="8时" width="180"> </el-table-column>
        <el-table-column prop="J" label="9时" width="180"> </el-table-column>
        <el-table-column prop="K" label="10时" width="180"> </el-table-column>
        <el-table-column prop="L" label="11时" width="180"> </el-table-column>
        <el-table-column prop="M" label="12时" width="180"> </el-table-column>
        <el-table-column prop="N" label="13时" width="180"> </el-table-column>
        <el-table-column prop="O" label="14时" width="180"> </el-table-column>
        <el-table-column prop="P" label="15时" width="180"> </el-table-column>
        <el-table-column prop="Q" label="16时" width="180"> </el-table-column>
        <el-table-column prop="R" label="17时" width="180"> </el-table-column>
        <el-table-column prop="S" label="18时" width="180"> </el-table-column>
        <el-table-column prop="T" label="19时" width="180"> </el-table-column>
        <el-table-column prop="U" label="20时" width="180"> </el-table-column>
        <el-table-column prop="V" label="21时" width="180"> </el-table-column>
        <el-table-column prop="W" label="22时" width="180"> </el-table-column>
        <el-table-column prop="X" label="23时" width="180"> </el-table-column>
      </el-table>
    </div>
    <div class="charts">
      <div
        id="main1"
        style="
          width: 1390px;
          height: 535px;
          background-color: #f0f0f0;
          display: flex;
          justify-content: center;
          align-items: center;
        "
      ></div>
    </div>
  </div>
</template>

<script>
import { getMapOfForecastDataOfPv } from "@/api/pv";
import * as echarts from "echarts";
export default {
  data() {
    return {
      value1: "",
      tableData: [
        {
          name: "光伏站",
          A: "",
          B: "",
          C: "",
          D: "",
          E: "",
          F: "",
          G: "",
          H: "",
          I: "",
          J: "",
          K: "",
          L: "",
          M: "",
          N: "",
          O: "",
          P: "",
          Q: "",
          R: "",
          S: "",
          T: "",
          U: "",
          V: "",
          W: "",
          X: "",
        },
      ],
      options: [{
          value: '选项1',
          label: 'ARIMA'
        }, {
          value: '选项2',
          label: 'SARIMA'
        }, {
          value: '选项3',
          label: 'ETS'
        }, {
          value: '选项4',
          label: 'SVR'
        }, {
          value: '选项5',
          label: 'Crossformer'
        }],
        value: ''
    };
  },
  methods: {
    onClick() {
      console.log(this.value)
      getMapOfForecastDataOfPv(this.value1, this.value).then((data) => {
        console.log(data);
        this.tableData[0].A = data[0];
        this.tableData[0].B = data[1];
        this.tableData[0].C = data[2];
        this.tableData[0].D = data[3];
        this.tableData[0].E = data[4];
        this.tableData[0].F = data[5];
        this.tableData[0].G = data[6];
        this.tableData[0].H = data[7];
        this.tableData[0].I = data[8];
        this.tableData[0].J = data[9];
        this.tableData[0].K = data[10];
        this.tableData[0].L = data[11];
        this.tableData[0].M = data[12];
        this.tableData[0].N = data[13];
        this.tableData[0].O = data[14];
        this.tableData[0].P = data[15];
        this.tableData[0].Q = data[16];
        this.tableData[0].R = data[17];
        this.tableData[0].S = data[18];
        this.tableData[0].T = data[19];
        this.tableData[0].U = data[20];
        this.tableData[0].V = data[21];
        this.tableData[0].W = data[22];
        this.tableData[0].X = data[23];

        var myChart = echarts.init(document.getElementById("main1"));
        var option;
        option = {
          title: {
            text: "光伏数据预测",
          },
          tooltip: {
            trigger: "axis",
            axisPointer: {
              type: "cross",
              crossStyle: {
                color: "#999",
              },
            },
          },
          // toolbox: {
          //   feature: {
          //     dataView: { show: true, readOnly: false },
          //     magicType: { show: true, type: ["pv"] },
          //     restore: { show: true },
          //     saveAsImage: { show: true },
          //   },
          // },
          legend: {
            // data: ["Evaporation", "Precipitation", "Temperature"],
            data: ["pv"],
          },
          xAxis: [
            {
              type: "category",
              data: [
                "0时",
                "1时",
                "2时",
                "3时",
                "4时",
                "5时",
                "6时",
                "7时",
                "8时",
                "9时",
                "10时",
                "11时",
                "12时",
                "13时",
                "14时",
                "15时",
                "16时",
                "17时",
                "18时",
                "19时",
                "20时",
                "21时",
                "22时",
                "23时",
              ],
              // axisPointer: {
              //   type: "shadow",
              // },
            },
          ],
          yAxis: {
            type: "value",
          },
          series: [
            {
              name: "pv",
              type: "line",
              tooltip: {
                valueFormatter: function (value) {
                  return value + " kW/h";
                },
              },
              data: [
                data[0],
                data[1],
                data[2],
                data[3],
                data[4],
                data[5],
                data[6],
                data[7],
                data[8],
                data[9],
                data[10],
                data[11],
                data[12],
                data[13],
                data[14],
                data[15],
                data[16],
                data[17],
                data[18],
                data[19],
                data[20],
                data[21],
                data[22],
                data[23],
              ],
            },
          ],
        };

        option && myChart.setOption(option);
      });
    },
  },
  mounted() {},
};
</script>

<style>
.all {
  width: 1400px;
  height: 650px;
  /* background-color: red; */
}
</style>
