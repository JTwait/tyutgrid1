<template>
  <div>
    <div style="display: flex">
      <!-- <div class="block">
        <el-date-picker v-model="value1" type="date" placeholder="选择日期">
        </el-date-picker>
      </div> -->
      <div>
        <el-select v-model="value" placeholder="请选择">
          <el-option
            v-for="item in options"
            :key="item.value"
            :label="item.label"
            :value="item.label"
          >
          </el-option>
        </el-select>
      </div>
      <div style="margin-left: 10px" @click="pvButton()">
        <el-button>光伏预测</el-button>
      </div>
      <div style="margin-left: 10px" @click="windButton()">
        <el-button>风电预测</el-button>
      </div>
      <div style="margin-left: 10px" @click="loadButton()">
        <el-button>负荷预测</el-button>
      </div>
    </div>
    <div>
      <el-dialog
        title="预测结果"
        :visible.sync="dialogVisible"
        width="60%"
        :before-close="handleClose"
      >
        <div
          id="main"
          style="
            width: 1080px;
            height: 600px;
            background-color: #f0f0f0;
            display: flex;
            justify-content: center;
            align-items: center;
          "
        ></div>
      </el-dialog>
    </div>
    <div>
      <el-table :data="tableData" style="width: 100%">
        <el-table-column prop="time" label="time" width="160">
        </el-table-column>
        <el-table-column prop="pvProduction" label="pvProduction" width="160">
        </el-table-column>
        <el-table-column
          prop="windProduction"
          label="windProduction"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="consumption" label="consumption" width="160">
        </el-table-column>
        <el-table-column
          prop="spotMarketPrice"
          label="spotMarketPrice"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="precip1hMm" label="precip1hMm" width="160">
        </el-table-column>
        <el-table-column prop="precipTypeIdx" label="precipTypeIdx" width="160">
        </el-table-column>
        <el-table-column prop="probPrecip1h" label="probPrecip1h" width="160">
        </el-table-column>
        <el-table-column prop="clearSkyRadW" label="clearSkyRadW" width="160">
        </el-table-column>
        <el-table-column
          prop="clearSkyEnergy1hJ"
          label="clearSkyEnergy1hJ"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="diffuseRadW" label="diffuseRadW" width="160">
        </el-table-column>
        <el-table-column
          prop="diffuseRad1hWh"
          label="diffuseRad1hWh"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="directRadW" label="directRadW" width="160">
        </el-table-column>
        <el-table-column prop="directRad1hWh" label="directRad1hWh" width="160">
        </el-table-column>
        <el-table-column prop="globalRadW" label="globalRadW" width="160">
        </el-table-column>
        <el-table-column prop="globalRad1hWh" label="globalRad1hWh" width="160">
        </el-table-column>
        <el-table-column
          prop="sunshineDuration1hMin"
          label="sunshineDuration1hMin"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="sunAzimuthD" label="sunAzimuthD" width="160">
        </el-table-column>
        <el-table-column prop="sunElevationD" label="sunElevationD" width="160">
        </el-table-column>
        <el-table-column
          prop="lowCloudCoverP"
          label="lowCloudCoverP"
          width="160"
        >
        </el-table-column>
        <el-table-column
          prop="mediumCloudCoverP"
          label="mediumCloudCoverP"
          width="160"
        >
        </el-table-column>
        <el-table-column
          prop="highCloudCoverP"
          label="highCloudCoverP"
          width="160"
        >
        </el-table-column>
        <el-table-column
          prop="totalCloudCoverP"
          label="totalCloudCoverP"
          width="160"
        >
        </el-table-column>
        <el-table-column
          prop="effectiveCloudCoverP"
          label="effectiveCloudCoverP"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="temp" label="temp" width="160">
        </el-table-column>
        <el-table-column
          prop="relativeHumidity2mP"
          label="relativeHumidity2mP"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="dewPoint2mC" label="dewPoint2mC" width="160">
        </el-table-column>
        <el-table-column prop="windSpeed2mMs" label="windSpeed2mMs" width="160">
        </el-table-column>
        <el-table-column prop="windDir2mD" label="windDir2mD" width="160">
        </el-table-column>
        <el-table-column prop="t10mC" label="t10mC" width="160">
        </el-table-column>
        <el-table-column
          prop="relativeHumidity10mP"
          label="relativeHumidity10mP"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="dewPoint10mC" label="dewPoint10mC" width="160">
        </el-table-column>
        <el-table-column
          prop="windSpeed10mMs"
          label="windSpeed10mMs"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="windDir10mD" label="windDir10mD" width="160">
        </el-table-column>
        <el-table-column prop="t50mC" label="t50mC" width="160">
        </el-table-column>
        <el-table-column
          prop="relativeHumidity50mP"
          label="relativeHumidity50mP"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="dewPoint50mC" label="dewPoint50mC" width="160">
        </el-table-column>
        <el-table-column
          prop="windSpeed50mMs"
          label="windSpeed50mMs"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="windDir50mD" label="windDir50mD" width="160">
        </el-table-column>
        <el-table-column prop="t100mC" label="t100mC" width="160">
        </el-table-column>
        <el-table-column
          prop="relativeHumidity100mP"
          label="relativeHumidity100mP"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="dewPoint100mC" label="dewPoint100mC" width="160">
        </el-table-column>
        <el-table-column
          prop="windSpeed100mMs"
          label="windSpeed100mMs"
          width="160"
        >
        </el-table-column>
        <el-table-column prop="windDir100mD" label="windDir100mD" width="160">
        </el-table-column>
      </el-table>
    </div>
    <div>
      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="dataDisplay"
      />
    </div>
  </div>
</template>

<script>
import { dataDisplay, pvButton, windButton, loadButton } from "@/api/PredictionModule";
import * as echarts from "echarts";
export default {
  data() {
    return {
      tableData: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
      },
      total: 0,
      value1: "",
      options: [
        {
          value: "选项1",
          label: "ARIMA",
        },
        {
          value: "选项2",
          label: "SARIMA",
        },
        {
          value: "选项3",
          label: "ETS",
        },
        {
          value: "选项4",
          label: "SVR",
        },
        {
          value: "选项5",
          label: "Crossformer",
        },
      ],
      value: "",
      dialogVisible: false,
    };
  },
  methods: {
    handleSizeChange(val) {
      console.log(`每页 ${val} 条`);
    },
    handleCurrentChange(val) {
      console.log(`当前页: ${val}`);
    },
    dataDisplay() {
      dataDisplay(this.queryParams).then((data) => {
        console.log(data);
        this.tableData = data.rows.map((item) => {
          if (item.time) {
            item.time = new Date(item.time)
              .toISOString()
              .replace("T", " ")
              .substring(0, 19);
          }
          return item;
        });
        this.total = data.total;
      });
    },
    pvButton() {
      this.dialogVisible = true;
      console.log(this.value);
      pvButton(this.value).then((data) => {
        console.log(data);
        var chartDom = document.getElementById("main");
        var myChart = echarts.init(chartDom);
        var option;
        option = {
          xAxis: {
            type: "category",
            data: [
              "0",
              "1",
              "2",
              "3",
              "4",
              "5",
              "6",
              "7",
              "8",
              "9",
              "10",
              "11",
              "12",
              "13",
              "14",
              "15",
              "16",
              "17",
              "18",
              "19",
              "20",
              "21",
              "22",
              "23",
            ],
          },
          yAxis: {
            type: "value",
          },
          series: [
            {
              data: data,
              type: "line",
              smooth: true,
            },
          ],
        };

        option && myChart.setOption(option);
      });
    },
    windButton() {
      this.dialogVisible = true;
      console.log(this.value);
      windButton(this.value).then((data) => {
        console.log(data);
        var chartDom = document.getElementById("main");
        var myChart = echarts.init(chartDom);
        var option;
        option = {
          xAxis: {
            type: "category",
            data: [
              "0",
              "1",
              "2",
              "3",
              "4",
              "5",
              "6",
              "7",
              "8",
              "9",
              "10",
              "11",
              "12",
              "13",
              "14",
              "15",
              "16",
              "17",
              "18",
              "19",
              "20",
              "21",
              "22",
              "23",
            ],
          },
          yAxis: {
            type: "value",
          },
          series: [
            {
              data: data,
              type: "line",
              smooth: true,
            },
          ],
        };

        option && myChart.setOption(option);
      });
    },
    loadButton() {
      this.dialogVisible = true;
      console.log(this.value);
      loadButton(this.value).then((data) => {
        console.log(data);
        var chartDom = document.getElementById("main");
        var myChart = echarts.init(chartDom);
        var option;
        option = {
          xAxis: {
            type: "category",
            data: [
              "0",
              "1",
              "2",
              "3",
              "4",
              "5",
              "6",
              "7",
              "8",
              "9",
              "10",
              "11",
              "12",
              "13",
              "14",
              "15",
              "16",
              "17",
              "18",
              "19",
              "20",
              "21",
              "22",
              "23",
            ],
          },
          yAxis: {
            type: "value",
          },
          series: [
            {
              data: data,
              type: "line",
              smooth: true,
            },
          ],
        };

        option && myChart.setOption(option);
      });
    },
    handleClose(done) {
      this.$confirm("确认关闭？")
        .then((_) => {
          // 关闭对话框
          done();

          // 清除 ECharts 数据
          const chartDom = document.getElementById("main");
          if (chartDom) {
            const myChart = echarts.init(chartDom);
            myChart.clear(); // 清除图表数据
          }
        })
        .catch((_) => {});
    },
  },
  created() {
    this.dataDisplay();
  },
};
</script>

<style></style>
