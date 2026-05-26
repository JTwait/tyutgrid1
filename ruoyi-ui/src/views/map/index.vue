<template>
  <div>
    <!-- <div style="width: 1875px; height: 40px"></div> -->
    <div id="container" style="width: 1875px; height: 970px">
      <div id="element-form" v-if="isFormVisible" style="position: absolute">
        <el-form
          ref="form"
          :model="form"
          label-width="80px"
          style="width: 500px; height: 450px"
        >
          <div style="width: 1400px; height: 37px; background-color: #299b48">
            <i
              class="el-icon-circle-close"
              style="font-size: 40px"
              @click="close"
            ></i>
          </div>
          <div id="box">
            <el-tabs v-model="activeName" type="card" @tab-click="handleClick">
              <el-tab-pane label="属性" name="first">
                <Attribute></Attribute>
              </el-tab-pane>
              <el-tab-pane label="历史数据" name="second">
                <HistoricalData></HistoricalData>
              </el-tab-pane>
              <el-tab-pane label="预测结果" name="third">
                <PredictionResults></PredictionResults>
              </el-tab-pane>
              <el-tab-pane label="气象数据" name="fourth">
                <MeteorologicalData></MeteorologicalData>
              </el-tab-pane>
            </el-tabs>
          </div>
        </el-form>
      </div>

      <div id="element-form" v-if="isFormVisible1" style="position: absolute">
        <el-form
          ref="form"
          :model="form"
          label-width="80px"
          style="width: 500px; height: 450px"
        >
          <div style="width: 1400px; height: 37px; background-color: #299b48">
            <i
              class="el-icon-circle-close"
              style="font-size: 40px"
              @click="close1"
            ></i>
          </div>
          <div id="box">
            <el-tabs v-model="activeName" type="card" @tab-click="handleClick">
              <el-tab-pane label="属性" name="first">
                <AttributeWind></AttributeWind>
              </el-tab-pane>
              <el-tab-pane label="历史数据" name="second">
                <HistoricalDataWind></HistoricalDataWind>
              </el-tab-pane>
              <el-tab-pane label="预测结果" name="third">
                <PredictionResultsWind></PredictionResultsWind>
              </el-tab-pane>
              <el-tab-pane label="气象数据" name="fourth">
                <MeteorologicalData></MeteorologicalData>
              </el-tab-pane>
            </el-tabs>
          </div>
        </el-form>
      </div>

      <div id="element-form" v-if="isFormVisible2" style="position: absolute">
        <el-form
          ref="form"
          :model="form"
          label-width="80px"
          style="width: 500px; height: 450px"
        >
          <div style="width: 1400px; height: 37px; background-color: #299b48">
            <i
              class="el-icon-circle-close"
              style="font-size: 40px"
              @click="close2"
            ></i>
          </div>
          <div id="box">
            <el-tabs v-model="activeName" type="card" @tab-click="handleClick">
              <el-tab-pane label="属性" name="first">
                <AttributeEnergy></AttributeEnergy>
              </el-tab-pane>
              <el-tab-pane label="历史数据" name="second">
                <HistoricalData></HistoricalData>
              </el-tab-pane>
              <el-tab-pane label="预测结果" name="third">
                <PredictionResults></PredictionResults>
              </el-tab-pane>
              <el-tab-pane label="气象数据" name="fourth">
                <MeteorologicalData></MeteorologicalData>
              </el-tab-pane>
            </el-tabs>
          </div>
        </el-form>
      </div>

      <div id="element-form" v-if="isFormVisible3" style="position: absolute">
        <el-form
          ref="form"
          :model="form"
          label-width="80px"
          style="width: 500px; height: 450px"
        >
          <div style="width: 1400px; height: 37px; background-color: #299b48">
            <i
              class="el-icon-circle-close"
              style="font-size: 40px"
              @click="close3"
            ></i>
          </div>
          <div id="box">
            <el-tabs v-model="activeName" type="card" @tab-click="handleClick">
              <el-tab-pane label="属性" name="first">
                <AttributeLoad></AttributeLoad>
              </el-tab-pane>
              <el-tab-pane label="历史数据" name="second">
                <HistoricalDataLoad></HistoricalDataLoad>
              </el-tab-pane>
              <el-tab-pane label="预测结果" name="third">
                <PredictionResultsLoad></PredictionResultsLoad>
              </el-tab-pane>
              <el-tab-pane label="气象数据" name="fourth">
                <MeteorologicalData></MeteorologicalData>
              </el-tab-pane>
            </el-tabs>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script>
import AMapLoader from "@amap/amap-jsapi-loader";
import HistoricalData from "./components/HistoricalData";
import HistoricalDataWind from "./components/HistoricalDataWind";
import HistoricalDataLoad from "./components/HistoricalDataLoad";
import PredictionResults from "./components/PredictionResults";
import Attribute from "./components/Attribute";
import AttributeWind from "./components/AttributeWind";
import AttributeEnergy from "./components/AttributeEnergy";
import AttributeLoad from "./components/AttributeLoad";
import MeteorologicalData from "./components/MeteorologicalData";
import PredictionResultsLoad from "./components/PredictionResultsLoad";
import PredictionResultsWind from "./components/PredictionResultsWind";

export default {
  name: "gaode",
  components: {
    HistoricalData,
    PredictionResults,
    Attribute,
    MeteorologicalData,
    AttributeWind,
    AttributeEnergy,
    AttributeLoad,
    HistoricalDataWind,
    HistoricalDataLoad,
    PredictionResultsWind,
    PredictionResultsLoad,
  },
  data() {
    return {
      map: null, // 初始化 map 对象
      form: {
        name: "",
        region: "",
        date1: "",
        date2: "",
        delivery: false,
        type: [],
        resource: "",
        desc: "",
      },
      isFormVisible: false, // 控制表单显示的状态
      isFormVisible1: false, // 控制表单显示的状态
      isFormVisible2: false, // 控制表单显示的状态
      isFormVisible3: false, // 控制表单显示的状态
      activeName: "first",
    };
  },
  methods: {
    handleClick(tab, event) {
      console.log(tab, event);
    },
    initMap() {
      const that = this; // 保存对 Vue 实例的引用
      AMapLoader.load({
        key: "238d7be52005fd6dc968e580537308a6", //此处填入我们注册账号后获取的Key
        version: "1.4.15", //指定要加载的 JSAPI 的版本，缺省时默认为 1.4.15
        plugins: ["Map3D", "AMap.DistrictSearch", "AMap.InfoWindow"], //需要使用的的插件列表，如比例尺'AMap.Scale'等
      })
        .then((AMap) => {
          var map = new AMap.Map("container", {
            //设置地图容器id
            // viewMode: "3D",
            defaultCursor: "pointer",
            expandZoomRange: true,
            zooms: [3, 20],
            pitch: 50,
            zoom: 5.2,
            center: [109, 32],
          });

          // 创建一个 icon
          var pvIcon = new AMap.Icon({
            size: new AMap.Size(70, 50),
            image: require("../../assets/images/光伏电厂.png"),
            imageSize: new AMap.Size(70, 50),
            // imageOffset: new AMap.Pixel(-5, -3),
          });

          // 将 icon 传入 marker
          var pvMarker = new AMap.Marker({
            position: new AMap.LngLat(116.397428, 39.90923),
            icon: pvIcon,
            offset: new AMap.Pixel(-13, -30),
          });

          var windIcon = new AMap.Icon({
            size: new AMap.Size(70, 60),
            image: require("../../assets/images/风电站.png"),
            imageSize: new AMap.Size(70, 60),
          });
          var windMarker = new AMap.Marker({
            position: new AMap.LngLat(87.617733, 43.792818),
            icon: windIcon,
            offset: new AMap.Pixel(-13, -30),
          });
          var energyIcon = new AMap.Icon({
            size: new AMap.Size(70, 60),
            image: require("../../assets/images/储能站.png"),
            imageSize: new AMap.Size(70, 60),
          });
          var energyMarker = new AMap.Marker({
            position: new AMap.LngLat(118.767413, 32.041544),
            icon: energyIcon,
            offset: new AMap.Pixel(-13, -30),
          });
          var loadIcon = new AMap.Icon({
            size: new AMap.Size(70, 60),
            image: require("../../assets/images/用电负荷.png"),
            imageSize: new AMap.Size(70, 60),
          });
          var loadMarker = new AMap.Marker({
            position: new AMap.LngLat(91.132212, 29.660361),
            icon: loadIcon,
            offset: new AMap.Pixel(-13, -30),
          });

          // 将 markers 添加到地图
          map.add([pvMarker, windMarker, energyMarker, loadMarker]);

          // 移除地图的 click 事件监听器
          // map.on("click", function (event) {
          //   console.log(event.lnglat);
          //   var p1 = [event.lnglat.lng, event.lnglat.lat];
          //   var p2 = [116.397428, 39.90923];
          //   var clickDistance = AMap.GeometryUtil.distance(p1, p2);
          //   console.log(clickDistance);
          //   if (clickDistance < 50000) {
          //     console.log("点击了节点");
          //     that.isFormVisible = !that.isFormVisible;
          //     console.log(that.isFormVisible);
          //   }
          // });

          // 为图片添加点击事件监听器
          pvMarker.on("click", function () {
            console.log("点击了图片");
            that.isFormVisible = !that.isFormVisible;
            console.log(that.isFormVisible);
          });
          windMarker.on("click", function () {
            console.log("点击了图片");
            that.isFormVisible1 = !that.isFormVisible1;
            console.log(that.isFormVisible1);
          });
          energyMarker.on("click", function () {
            console.log("点击了图片");
            that.isFormVisible2 = !that.isFormVisible2;
            console.log(that.isFormVisible2);
          });
          loadMarker.on("click", function () {
            console.log("点击了图片");
            that.isFormVisible3 = !that.isFormVisible3;
            console.log(that.isFormVisible3);
          });
        })
        .catch((e) => {
          console.log(e);
        });
    },
    onSubmit() {
      console.log("submit!");
    },
    close() {
      this.isFormVisible = !this.isFormVisible;
    },
    close1() {
      this.isFormVisible1 = !this.isFormVisible1;
    },
    close2() {
      this.isFormVisible2 = !this.isFormVisible2;
    },
    close3() {
      this.isFormVisible3 = !this.isFormVisible3;
    },
  },
  mounted() {
    // DOM初始化完成进行地图初始化
    this.initMap();
  },
};
</script>

<style>
#container {
  /* width: 300px;
  height: 180px; */
  position: relative; /* 确保容器可以有 z-index */
  display: flex; /* 启用 Flexbox 布局 */
  justify-content: center; /* 水平居中 */
  align-items: center; /* 垂直居中 */
}
/* 给 form 表单添加样式 */
#element-form {
  position: relative; /* 确保可以有 z-index */
  z-index: 150; /* 设置一个更高的 z-index 值 */
  width: 1400px; /* 根据需要调整宽度 */
  height: 750px; /* 根据需要调整高度 */
  background-color: #ffffff; /* 背景颜色 */
  box-sizing: border-box; /* 确保 padding 不会影响宽度和高度 */
  /* margin: 100px 0 0 500px; */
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
  width: 1400px;
  height: 715px;
  border: 5px solid #299b48; /* 设置边框 */
}
</style>
