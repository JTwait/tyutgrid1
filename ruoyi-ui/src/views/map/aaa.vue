<template>
  <div>
    <div style="width: 1875px; height: 40px"></div>
    <div id="container" style="width: 1875px; height: 930px">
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
    </div>
  </div>
</template>

<script>
import AMapLoader from "@amap/amap-jsapi-loader";
import HistoricalData from "./components/HistoricalData";
import PredictionResults from "./components/PredictionResults";
import Attribute from "./components/Attribute";
import MeteorologicalData from "./components/MeteorologicalData";

export default {
  name: "gaode",
  components: {
    HistoricalData,
    PredictionResults,
    Attribute,
    MeteorologicalData
  },
  data() {
    return {
      map: null, //初始化 map 对象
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
            viewMode: "3D",
            defaultCursor: "pointer",
            expandZoomRange: true,
            zooms: [3, 20],
            pitch: 50,
            zoom: 5.2,
            center: [109, 32],
          });

          var object3Dlayer = new AMap.Object3DLayer({
            zIndex: 110,
            opacity: 1,
          });
          map.add(object3Dlayer);

          function lnglatToG20(lnglat) {
            lnglat = map.lngLatToGeodeticCoord(lnglat);
            lnglat.x = AMap.Util.format(lnglat.x, 3);
            lnglat.y = AMap.Util.format(lnglat.y, 3);
            return lnglat;
          }

          // 创建3D线条对象
          var lines = new AMap.Object3D.Line();
          var lineGeo = lines.geometry;

          var arr = [
            [116.397428, 39.90923],
            [121.472644, 31.231706],
            [118.767413, 32.041544],
            [87.617733, 43.792818],
            [91.132212, 29.660361],
          ];

          for (var i = 0; i < arr.length; i += 1) {
            var center = lnglatToG20(arr[i]);
            var size = 25;
            var height = -size * 100000;

            // 连线
            // lineGeo.vertices.push(center.x, center.y, 0);
            // lineGeo.vertexColors.push(0, 1, 1, 1);
            // lineGeo.vertices.push(center.x, center.y, height);
            // lineGeo.vertexColors.push(0, 1, 1, 1);

            // lines.needUpdate = true;
            // lines.reDraw();

            // 创建3D圆形点对象
            var points3D = new AMap.Object3D.RoundPoints({
              transparent: true,
              // 使用自定义图片
              icon: new AMap.Icon({
                size: new AMap.Size(50, 50), // 图标大小
                image: "../../assets/icons/svg/button.svg", // 替换为你的图片URL
                imageSize: new AMap.Size(50, 50), // 图标实际显示的大小
              }),
              opacity: 1,
            });
            var pointsGeo = points3D.geometry;

            // 创建气球效果
            pointsGeo.vertices.push(center.x, center.y, 0); // 地面上的点
            pointsGeo.pointSizes.push(size);
            pointsGeo.vertexColors.push(0, 0, 1, 1);

            // pointsGeo.vertices.push(center.x, center.y, height); // 空中的点（气球）
            // pointsGeo.pointSizes.push(size);
            // //修改气球颜色
            // pointsGeo.vertexColors.push(0, 0, 1, 1);

            points3D.borderColor = [0.4, 0.8, 1, 1];
            points3D.borderWeight = 3;
            // 将3D线条和3D圆形点对象添加到3D图层中
            object3Dlayer.add(lines);
            object3Dlayer.add(points3D);
          }

          // var marker = new AMap.Marker({
          //   position: new AMap.LngLat(116.397428, 39.90923),
          //   icon: new AMap.Icon({
          //     size: new AMap.Size(40, 50), // 图标的宽高
          //     image: "你的图片URL", // 指定图标的图片地址
          //     imageSize: new AMap.Size(40, 50), // 图标的实际显示大小
          //   }),
          // });
          // marker.setMap(map);

          map.on("click", function (event) {
            console.log(event.lnglat);
            // console.log([arr[4][0], arr[4][1]])
            for (var i = 0; i < arr.length; i++) {
              // var center = lnglatToG20(arr[i]);
              var p1 = [event.lnglat.lng, event.lnglat.lat];
              var p2 = [arr[i][0], arr[i][1]];
              var clickDistance = AMap.GeometryUtil.distance(p1, p2);
              console.log(clickDistance);
              if (clickDistance < 40000) {
                console.log("点击了节点");
                that.isFormVisible = !that.isFormVisible;
                console.log(that.isFormVisible);
                break;
              }
            }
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
  },
  mounted() {
    //DOM初始化完成进行地图初始化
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
