<template>
  <div>
    <div>
      <div>
        <div class="main" style="background-color: #0b1520">
          <div class="left" style="background-color: #192330">
            <div class="coin-menu">
              <!-- style="background-color: red" -->
              <div class="input-wrapper">
                <el-input
                  class="wrapper-input"
                  placeholder="请输入内容"
                  v-model="input"
                  clearable
                >
                </el-input>
                <el-button
                  class="wrapper-button"
                  icon="el-icon-search"
                ></el-button>
              </div>
              <div class="wrapper-table">
                <h3 style="color: white">卖家列表</h3>
                <el-table
                  :data="tableData"
                  style="width: 390px; margin-left: 5px"
                  :default-sort="{ prop: 'date', order: 'descending' }"
                  :header-cell-style="{ background: '#192330 !important' ,color:'#ededed  !important'}"
                  :cell-style="{ background: '#192330 !important' ,color:'#ededed  !important'}"
                >
                  <el-table-column
                    prop="date"
                    label="日期"
                    sortable
                    width="100"
                  ></el-table-column>
                  <el-table-column
                    prop="id"
                    label="卖家id"
                    width="100"
                    :formatter="formatter1"
                  >
                  </el-table-column>
                  <el-table-column
                    prop="name"
                    label="卖家姓名"
                    width="100"
                    :formatter="formatter2"
                  >
                  </el-table-column>
                  <el-table-column prop="stock" label="交易量" sortable>
                  </el-table-column>
                </el-table>
              </div>
            </div>
          </div>
          <div class="center">
            <div class="symbol" style="background-color: #192330">
              <div class="item">
                <div>
                  <div class="in_item">
                    <span class="text">最新</span>
                  </div>
                  <div class="under_in_item">
                    <span class="text">1111</span>
                  </div>
                </div>
                <div>
                  <div class="in_item">
                    <span class="text">改变</span>
                  </div>
                  <div class="under_in_item">
                    <span class="text">1111</span>
                  </div>
                </div>
                <div>
                  <div class="in_item">
                    <span class="text">高等</span>
                  </div>
                  <div class="under_in_item">
                    <span class="text">1111</span>
                  </div>
                </div>
                <div>
                  <div class="in_item">
                    <span class="text">降低</span>
                  </div>
                  <div class="under_in_item">
                    <span class="text">1111</span>
                  </div>
                </div>
                <div>
                  <div class="in_item">
                    <span class="text">量</span>
                  </div>
                  <div class="under_in_item">
                    <span class="text">1111</span>
                  </div>
                </div>
              </div>
            </div>
            <div class="img-table" style="background-color: #192330">
              <div>
                <el-tabs
                  v-model="activeName"
                  type="card"
                  @tab-click="handleClick"
                >
                  <el-tab-pane label="M1" name="first">
                    <div
                      id="main_m"
                      style="width: 950px; height: 450px; margin: 0 0 0 -35px"
                    ></div>
                  </el-tab-pane>
                  <el-tab-pane label="H1" name="second">
                    <div
                      id="main_h"
                      style="width: 950px; height: 450px; margin: 0 0 0 -35px"
                    ></div>
                  </el-tab-pane>
                  <el-tab-pane label="D1" name="third">
                    <div
                      id="main_d"
                      style="width: 950px; height: 450px; margin: 0 0 0 -35px"
                    ></div>
                  </el-tab-pane>
                </el-tabs>
              </div>
            </div>
            <div class="trade_wrap" style="background-color: #192330">
              <div>
                <el-tabs
                  v-model="activeName2"
                  type="card"
                  @tab-click="handleClick2"
                >
                  <el-tab-pane label="限定价格" name="first">
                    <div class="trade_bd">
                      <div class="panel_buy">
                        <div class="buy_text">
                          <span class="text">存款 </span>
                          <span class="text">可用 </span>
                          <span class="text">9999999999 </span>
                          <span class="text">元</span>
                        </div>
                        <div class="buy_input">
                          <el-input
                            v-model="input1"
                            placeholder="请输入内容"
                          ></el-input>
                        </div>
                        <div class="buy_input">
                          <el-input
                            v-model="input2"
                            placeholder="请输入内容"
                          ></el-input>
                        </div>
                        <div class="block">
                          <span class="demonstration"></span>
                          <el-slider v-model="value1"></el-slider>
                        </div>
                        <div>
                           <el-button class="buy_button" type="success">买入</el-button>
                        </div>
                      </div>
                      <div class="panel_sell">
                        <div class="sell_text">
                          <span class="text">存量 </span>
                          <span class="text">可用 </span>
                          <span class="text">9999999999 </span>
                          <span class="text">千瓦时</span>
                        </div>
                        <div class="sell_input">
                          <el-input
                            v-model="input3"
                            placeholder="请输入内容"
                          ></el-input>
                        </div>
                        <div class="sell_input">
                          <el-input
                            v-model="input4"
                            placeholder="请输入内容"
                          ></el-input>
                        </div>
                        <div class="block">
                          <span class="demonstration"></span>
                          <el-slider v-model="value2"></el-slider>
                        </div>
                        <div>
                           <el-button class="sell_button" type="danger">卖出</el-button>
                        </div>
                      </div>
                    </div>
                  </el-tab-pane>
                  <el-tab-pane label="市场价格" name="second">
                    <div class="trade_bd">
                      <div class="panel_buy">
                        <div class="buy_text">
                          <span class="text">存款 </span>
                          <span class="text">可用 </span>
                          <span class="text">9999999999 </span>
                          <span class="text">元</span>
                        </div>
                        <div class="buy_input">
                          <el-input
                            v-model="input5"
                            placeholder="请输入内容"
                          ></el-input>
                        </div>
                        <div class="buy_input">
                          <el-input
                            v-model="input6"
                            placeholder="请输入内容"
                          ></el-input>
                        </div>
                        <div class="block">
                          <span class="demonstration"></span>
                          <el-slider v-model="value3"></el-slider>
                        </div>
                        <div>
                           <el-button class="buy_button" type="success">买入</el-button>
                        </div>
                      </div>
                      <div class="panel_sell">
                        <div class="sell_text">
                          <span class="text">存量 </span>
                          <span class="text">可用 </span>
                          <span class="text">9999999999 </span>
                          <span class="text">千瓦时</span>
                        </div>
                        <div class="sell_input">
                          <el-input
                            v-model="input7"
                            placeholder="请输入内容"
                          ></el-input>
                        </div>
                        <div class="sell_input">
                          <el-input
                            v-model="input8"
                            placeholder="请输入内容"
                          ></el-input>
                        </div>
                        <div class="block">
                          <span class="demonstration"></span>
                          <el-slider v-model="value4"></el-slider>
                        </div>
                        <div>
                           <el-button class="sell_button" type="danger">卖出</el-button>
                        </div>
                      </div>
                    </div>
                  </el-tab-pane>
                </el-tabs>
              </div>
            </div>
          </div>
          <div class="right" style="background-color: #192330">
            <div class="right_main">
              <el-table
                  :data="tableData1"
                  style="width: 390px; margin-left: 5px"
                  :header-cell-style="{ background: '#192330 !important' ,color:'#ededed  !important'}"
                  :cell-style="{ background: '#192330 !important' ,color:'#ededed  !important'}"
                >
                  <el-table-column
                    prop="price"
                    label="价格"
                    width="130"
                  ></el-table-column>
                  <el-table-column
                    prop="num"
                    label="数量"
                    width="130"
                  >
                  </el-table-column>
                  <el-table-column
                    prop="total"
                    label="总量"
                    width="120"
                  >
                  </el-table-column>
                </el-table>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from "echarts";
export default {
  data() {
    return {
      activeName: "first",
      activeName2: "first",
      input1: "62733.64",
      input2: "",
      input3: "62733.64",
      input4: "",
      input5: "",
      input6: "",
      input7: "",
      input8: "",
      value1: 0,
      value2: 0,
      value3: 0,
      value4: 0,
      tableData: [
        {
          date: "2016-05-02",
          id: "10010101",
          name: "王小虎",
          stock: "10000",
        },
        {
          date: "2016-05-04",
          id: "10010101",
          name: "王小虎",
          stock: "900",
        },
      ],
      tableData1: [
        {
          price: "62781.30",
          num: "6.84385930",
          total: "73.87010409",
        },
        {
          price: "62781.30",
          num: "6.84385930",
          total: "73.87010409",
        },
        {
          price: "62781.30",
          num: "6.84385930",
          total: "73.87010409",
        },
        {
          price: "62781.30",
          num: "6.84385930",
          total: "73.87010409",
        },
        {
          price: "62781.30",
          num: "6.84385930",
          total: "73.87010409",
        },
      ],
    };
  },
  methods: {
    formatTooltip(val) {
      return val / 100;
    },
    handleClick2(tab, event) {
      console.log(tab, event);
    },
    handleClick(tab, event) {
      console.log(tab.label, event);
      switch (tab.label) {
        case "M1":
          var myChart = echarts.init(document.getElementById("main_m"));
          var option;
          option = {
            xAxis: {
              type: "category",
              data: ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"],
            },
            yAxis: {
              type: "value",
            },
            series: [
              {
                data: [120, 200, 150, 80, 70, 110, 130],
                type: "line",
                symbol: "triangle",
                symbolSize: 20,
                lineStyle: {
                  color: "#5470C6",
                  width: 4,
                  type: "dashed",
                },
                itemStyle: {
                  borderWidth: 3,
                  borderColor: "#EE6666",
                  color: "yellow",
                },
              },
            ],
          };

          option && myChart.setOption(option);
          break;
        case "H1":
          var myChart = echarts.init(document.getElementById("main_h"));
          var option;
          option = {
            xAxis: {
              type: "category",
              data: ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"],
            },
            yAxis: {
              type: "value",
            },
            series: [
              {
                data: [120, 200, 150, 80, 70, 110, 230],
                type: "line",
                symbol: "triangle",
                symbolSize: 20,
                lineStyle: {
                  color: "#5470C6",
                  width: 4,
                  type: "dashed",
                },
                itemStyle: {
                  borderWidth: 3,
                  borderColor: "#EE6666",
                  color: "yellow",
                },
              },
            ],
          };

          option && myChart.setOption(option);
          break;
        case "D1":
          var myChart = echarts.init(document.getElementById("main_d"));
          var option;
          option = {
            xAxis: {
              type: "category",
              data: ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"],
            },
            yAxis: {
              type: "value",
            },
            series: [
              {
                data: [120, 200, 150, 80, 70, 110, 330],
                type: "line",
                symbol: "triangle",
                symbolSize: 20,
                lineStyle: {
                  color: "#5470C6",
                  width: 4,
                  type: "dashed",
                },
                itemStyle: {
                  borderWidth: 3,
                  borderColor: "#EE6666",
                  color: "yellow",
                },
              },
            ],
          };

          option && myChart.setOption(option);
          break;
      }
    },
    formatter1(row, column) {
      return row.id;
    },
    formatter2(row, column) {
      return row.name;
    },
  },
  mounted() {
    // this.$nextTick(function () {
    //   this.handleClick("main_m", this.chartData);
    // });
    // this.$nextTick(function () {
    //   this.handleClick("main_h", this.chartData);
    // });
    // this.$nextTick(function () {
    //   this.handleClick("main_d", this.chartData);
    // });
  },
};
</script>

<style>
.main {
  display: flex; /* 启用Flexbox布局 */
  flex-direction: row;
}
.left {
  margin: 5px 0 5px 5px;
}
.right {
  margin: 5px 0 5px 5px;
  width: 380px;
}
.coin-menu {
  width: 400px;
  height: 860px;
  display: flex; /* 启用Flexbox布局 */
  flex-direction: column;
}
.wrapper-input {
  width: 300px;
  margin-left: 15px;
}
.input-wrapper {
  margin-top: 5px;
  margin-left: 4px;
}
.wrapper-table {
  flex-grow: 1; /* 允许扩展以填满剩余空间 */
}
h3 {
  text-align: center;
}
.symbol {
  width: 870px;
  height: 100px;
  margin: 5px 0 0 5px;
}
.img-table {
  width: 870px;
  height: 470px;
  margin: 5px 0 0 5px;
}
.trade_wrap {
  width: 870px;
  height: 280px;
  margin: 5px 0 0 5px;
}
.trade_bd {
  display: flex; /* 启用Flexbox布局 */
  flex-direction: row; /* 水平排列子元素 */
}
.item {
  display: flex; /* 启用Flexbox布局 */
  flex-direction: row; /* 水平排列子元素 */
  justify-content: center;
  align-items: flex-start; /* 垂直对齐方式改为flex-start，即顶部对齐 */
}
.text {
  color: white;
  /* text-align: center; */
}
.in_item {
  display: flex; /* 启用Flexbox布局 */
  flex-direction: column; /* 垂直排列子元素 */
  justify-content: center;
  align-items: center; /* 垂直居中 */
  width: 50px;
  height: 25px;
  margin: 20px 0 0 100px; /* 根据需要调整外边距 */
  /* background-color: red; */
}
.under_in_item {
  display: flex; /* 启用Flexbox布局 */
  flex-direction: column; /* 垂直排列子元素 */
  justify-content: center;
  align-items: center; /* 垂直居中 */
  width: 50px;
  height: 25px;
  margin: 0 0 0 100px; /* 根据需要调整外边距 */
  /* background-color: green; */
}
.panel_buy {
  width: 420px;
  height: 220px;
  /* background-color: red; */
  margin: 0 0 0 10px;
}
.panel_sell {
  width: 420px;
  height: 220px;
  /* background-color: green; */
  margin: 0 0 0 10px;
}
.buy_text, .sell_text {
  /* display: flex; */
  margin-top: 10px;
}
.buy_input, .sell_input {
  margin: 10px 0 0 10px;
  width: 400px;

}
.block {
  margin: 10px 0 0 10px;
  width: 400px;
}
.buy_button, .sell_button {
  margin: 5px 0 0 10px;
  width: 400px;
}
</style>
