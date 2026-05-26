<template>
  <div class="sell-main">
    <div class="title">
      <span class="title-text">信息总览</span>
    </div>
    <div class="sell-card">
      <el-card class="card" shadow="always">
        <div class="card-div">
          <div class="text">
            <span class="card-text">设备数量</span>
            <h1 class="card-text">{{ formData.number }}</h1>
          </div>
          <div class="png">
            <img src="../assets/images/设备数量.png" alt="" />
          </div>
        </div>
      </el-card>
      <el-card class="card" shadow="always">
        <div class="card-div">
          <div class="text">
            <span class="card-text">设备产量</span>
            <h1 class="card-text">{{ formData.output }}</h1>
          </div>
          <div class="png">
            <img src="../assets/images/设备产量统计.png" alt="" />
          </div>
        </div>
      </el-card>
      <el-card class="card" shadow="always">
        <div class="card-div">
          <div class="text">
            <span class="card-text">用户数量</span>
            <h1 class="card-text">{{ formData.trading }}</h1>
          </div>
          <div class="png">
            <img src="../assets/images/用户数量.png" alt="" />
          </div>
        </div>
      </el-card>
      <el-card class="card" shadow="always">
        <div class="card-div">
          <div class="text">
            <span class="card-text">总收益</span>
            <h1 class="card-text">{{ formData.profit }}</h1>
          </div>
          <div class="png">
            <img src="../assets/images/收益.png" alt="" />
          </div>
        </div>
      </el-card>
    </div>
    <div class="sell-chart">
      <div class="chart-card">
        <div id="main" style="width: 810px; height: 345px"></div>
      </div>
      <div class="chart-card">
        <div id="main1" style="width: 810px; height: 345px"></div>
      </div>
      <div class="chart-card">
        <div id="main2" style="width: 810px; height: 345px"></div>
      </div>
      <div class="chart-card">
        <div id="main3" style="width: 810px; height: 345px"></div>
      </div>
    </div>
  </div>
</template>

<script>
import { getUserListTotal } from "@/api/home";
import * as echarts from "echarts";
export default {
  data() {
    return {
      formData: { number: "20", output: "130", trading: "0", profit: "200" },
    };
  },
  created() {
    this.getList();
  },
  methods: {
    getList() {
      getUserListTotal().then((data) => {
        console.log(data);
        this.formData.trading = data;
      });
    },
    test() {
      var myChart = echarts.init(document.getElementById("main"));
      var option;
      option = {
        title: {
          text: "设备数量",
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
        toolbox: {
          feature: {
            dataView: { show: true, readOnly: false },
            magicType: { show: true, type: ["line", "bar"] },
            restore: { show: true },
            saveAsImage: { show: true },
          },
        },
        legend: {
          data: ["光伏", "风电", "储能", "负荷"],
        },
        xAxis: [
          {
            type: "category",
            data: ["光伏", "风电", "储能", "负荷"],
            axisPointer: {
              type: "shadow",
            },
          },
        ],
        yAxis: [
          {
            type: "value",
            name: "设备数量",
            axisLabel: {
              formatter: "{value} ",
            },
          },
        ],
        series: [
          {
            data: [
              {
                value: 3,
                itemStyle: {
                  color: "#748ede",
                },
              },
              {
                value: 5,
                itemStyle: {
                  color: "#9ecf8e",
                },
              },
              {
                value: 5,
                itemStyle: {
                  color: "#f2cc76",
                },
              },
              {
                value: 7,
                itemStyle: {
                  color: "#e87e82",
                },
              },
            ],
            type: "bar",
          },
        ],
      };
      option && myChart.setOption(option);
    },
    test1() {
      var myChart = echarts.init(document.getElementById("main1"));
      var option;
      option = {
        title: {
          text: "设备产量",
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
        toolbox: {
          feature: {
            dataView: { show: true, readOnly: false },
            magicType: { show: true, type: ["line", "bar"] },
            restore: { show: true },
            saveAsImage: { show: true },
          },
        },
        legend: {
          data: ["光伏", "风电", "储能", "负荷"],
        },
        xAxis: [
          {
            type: "category",
            data: ["光伏", "风电", "储能", "负荷"],
            axisPointer: {
              type: "shadow",
            },
          },
        ],
        yAxis: [
          {
            type: "value",
            name: "发电量/用电量",
            axisLabel: {
              formatter: "{value} kWh",
            },
          },
        ],
        series: [
          {
            data: [
              {
                value: 40,
                itemStyle: {
                  color: "#748ede",
                },
              },
              {
                value: 60,
                itemStyle: {
                  color: "#9ecf8e",
                },
              },
              {
                value: 30,
                itemStyle: {
                  color: "#f2cc76",
                },
              },
              {
                value: -130,
                itemStyle: {
                  color: "#e87e82",
                },
              },
            ],
            type: "bar",
          },
        ],
      };

      option && myChart.setOption(option);
    },
    test2() {
      var myChart = echarts.init(document.getElementById("main2"));
      var option;
      option = {
        title: {
          text: "用户数量",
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
        toolbox: {
          feature: {
            dataView: { show: true, readOnly: false },
            magicType: { show: true, type: ["line", "bar"] },
            restore: { show: true },
            saveAsImage: { show: true },
          },
        },
        legend: {
          data: ["光伏", "风电", "储能", "负荷"],
        },
        xAxis: [
          {
            type: "category",
            data: ["光伏", "风电", "储能", "负荷"],
            axisPointer: {
              type: "shadow",
            },
          },
        ],
        yAxis: [
          {
            type: "value",
            name: "用户数量",
            axisLabel: {
              formatter: "{value}",
            },
          },
        ],
        series: [
          {
            data: [
              {
                value: 2,
                itemStyle: {
                  color: "#748ede",
                },
              },
              {
                value: 3,
                itemStyle: {
                  color: "#9ecf8e",
                },
              },
              {
                value: 2,
                itemStyle: {
                  color: "#f2cc76",
                },
              },
              {
                value: 1,
                itemStyle: {
                  color: "#e87e82",
                },
              },
            ],
            type: "bar",
          },
        ],
      };

      option && myChart.setOption(option);
    },
    test3() {
      var myChart = echarts.init(document.getElementById("main3"));
      var option;
      option = {
        title: {
          text: "总收益",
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
        toolbox: {
          feature: {
            dataView: { show: true, readOnly: false },
            magicType: { show: true, type: ["line", "bar"] },
            restore: { show: true },
            saveAsImage: { show: true },
          },
        },
        legend: {
          data: ["光伏", "风电", "储能", "负荷"],
        },
        xAxis: [
          {
            type: "category",
            data: ["光伏", "风电", "储能", "负荷"],
            axisPointer: {
              type: "shadow",
            },
          },
        ],
        yAxis: [
          {
            type: "value",
            name: "Precipitation",
            axisLabel: {
              formatter: "{value} 万元",
            },
          },
        ],
        series: [
          {
            data: [
              {
                value: 60,
                itemStyle: {
                  color: "#748ede",
                },
              },
              {
                value: 80,
                itemStyle: {
                  color: "#9ecf8e",
                },
              },
              {
                value: 20,
                itemStyle: {
                  color: "#f2cc76",
                },
              },
              {
                value: 40,
                itemStyle: {
                  color: "#e87e82",
                },
              },
            ],
            type: "bar",
          },
        ],
      };

      option && myChart.setOption(option);
    },
  },
  mounted() {
    this.$nextTick(function () {
      this.test("main", this.chartData);
    });
    this.$nextTick(function () {
      this.test1("main1", this.chartData);
    });
    this.$nextTick(function () {
      this.test2("main2", this.chartData);
    });
    this.$nextTick(function () {
      this.test3("main3", this.chartData);
    });
  },
};
</script>

<style>
.sell-main {
  /* background-color: red; */
  width: 1660px;
  height: 860px;
  margin: 5px 0 0 5px;
  display: flex; /* 启用Flexbox布局 */
  flex-direction: column; /* 垂直排列子元素 */
}
.sell-card {
  /* background-color: green; */
  width: 1650px;
  height: 180px;
  margin: 5px 0 0 5px;
  display: flex; /* 启用Flexbox布局 */
  flex-direction: row; /* 水平排列子元素 */
}
.sell-chart {
  /* background-color: blue; */
  display: grid; /* 启用网格布局 */
  grid-template-columns: repeat(2, 1fr); /* 创建两列，每列等宽 */
  grid-template-rows: repeat(2, 1fr); /* 创建两行，每行等宽 */
  gap: 10px; /* 设置网格项之间的间隔 */
  width: 1650px;
  height: 660px;
  margin: 5px 0 0 5px;
}
.card {
  /* background-color: red; */
  width: 320px;
  height: 150px;
  margin: 15px 50px 0 50px;
}
.title {
  margin: 10px 0 0 30px;
}
.title-text {
  font-family: "Helvetica", sans-serif; /* 只修改标题的字体 */
  font-size: 26px; /* 设置标题的字体大小 */
  color: #5116da; /* 设置标题的颜色 */
  font-weight: bold; /* 将标题文本设置为加粗 */
}
.card-text {
  color: black;
  font-size: 20px; /* 设置标题的字体大小 */
}
.card-div {
  /* background-color: red; */
  display: flex; /* 启用Flexbox布局 */
  flex-direction: row; /* 水平排列子元素 */
  margin: 15px 0 0 0;
}
.png {
  margin: 0 0 0 100px;
}
.chart-card {
  width: 810px; /* 设置宽度为网格一半的宽度减去间隔 */
  height: 315px; /* 设置高度为网格一半的高度减去间隔 */
  /* background-color: red; */
  margin: 5px 0 0 10px; /* 移除margin，因为间隔已经通过gap设置 */
}
</style>
