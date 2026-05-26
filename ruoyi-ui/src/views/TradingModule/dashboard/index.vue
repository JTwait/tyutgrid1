<template>
  <div class="main">
    <div class="left">
      <div
        id="main"
        style="
          width: 800px;
          height: 800px;
          background-color: #f0f0f0;
          display: flex;
          justify-content: center;
          align-items: center;
        "
      ></div>
    </div>
    <div class="right">
      <div
        id="main1"
        style="
          width: 800px;
          height: 800px;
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
import * as echarts from "echarts";
export default {
  data() {
    return {};
  },
  methods: {
    test() {
      var myChart = echarts.init(document.getElementById("main"));
      var option;
      option = {
        tooltip: {
          trigger: "item",
        },
        legend: {
          top: "5%",
          left: "center",
        },
        series: [
          {
            name: "Access From",
            type: "pie",
            radius: ["40%", "70%"],
            avoidLabelOverlap: false,
            itemStyle: {
              borderRadius: 10,
              borderColor: "#fff",
              borderWidth: 2,
            },
            label: {
              show: false,
              position: "center",
            },
            emphasis: {
              label: {
                show: true,
                fontSize: 40,
                fontWeight: "bold",
              },
            },
            labelLine: {
              show: false,
            },
            data: [
              { value: 1048, name: "光伏" },
              { value: 735, name: "风电" },
              { value: 580, name: "储能" },
              { value: 484, name: "负荷" },
            ],
          },
        ],
      };
      option && myChart.setOption(option);
    },

    test1() {
      var myChart = echarts.init(document.getElementById("main1"));
      var option;
      option = {
        xAxis: {
          type: "category",
          data: ["光伏", "风电", "储能", "负荷"],
        },
        yAxis: {
          type: "value",
        },
        series: [
          {
            data: [
              {
                value: 1048,
                itemStyle: {
                  color: "#748ede",
                },
              },
              {
                value: 735,
                itemStyle: {
                  color: "#9ecf8e",
                },
              },
              {
                value: 580,
                itemStyle: {
                  color: "#f2cc76",
                },
              },
              {
                value: 484,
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
  },
};
</script>

<style>
.main {
  width: 1700px;
  height: 850px;
  display: flex; /* 启用Flexbox布局 */
  flex-direction: row; /* 水平排列子元素 */
  /* background-color: red; */
}
.left {
  width: 800px;
  height: 800px;
  margin-left: 20px;
  margin-top: 20px;
  /* background-color: blue; */
}
.right {
  width: 800px;
  height: 800px;
  margin-left: 50px;
  margin-top: 20px;
  /* background-color: green; */
}
</style>
