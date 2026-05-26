<template>
  <div class="attribute">
    <el-form class="attributeForm" ref="form" :model="form" label-width="80px">
      <!-- 基本信息 -->
      <div class="essentialInformation">
        <h2>基本信息:</h2>
        <div class="demo">
          <h3>标称电压：</h3>
          <el-select
            v-model="value"
            disabled
            placeholder="请选择"
            style="width: 120px"
          >
            <el-option
              v-for="item in options"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            >
            </el-option>
          </el-select>
          <h3>kV</h3>
        </div>
        <div class="demo">
          <h3>额定电压：</h3>
          <el-select v-model="value1" placeholder="请选择" style="width: 120px">
            <el-option
              v-for="item in options1"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            >
            </el-option>
          </el-select>
          <h3>kV</h3>
        </div>
        <div class="demo">
          <h3>相柄：</h3>
          <el-select v-model="value2" placeholder="请选择" style="width: 120px">
            <el-option
              v-for="item in options2"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            >
            </el-option>
          </el-select>
        </div>
        <div class="demo">
          <h3>运行：</h3>
          <el-select v-model="value3" placeholder="请选择" style="width: 120px">
            <el-option
              v-for="item in options3"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            >
            </el-option>
          </el-select>
        </div>
        <div class="demo">
          <h3>状态：</h3>
          <el-select v-model="value4" placeholder="请选择" style="width: 120px">
            <el-option
              v-for="item in options4"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            >
            </el-option>
          </el-select>
        </div>
      </div>
      <!-- 功率设置 -->
      <div class="powerSetting">
        <h2>功率设置：</h2>
        <div class="demo1">
          <h3>额定KVA：</h3>
          <el-input
            placeholder="请输入内容"
            v-model="input"
            clearable
            style="width: 100px"
          >
          </el-input>
        </div>
        <div class="demo1">
          <h3>额定功率因数：</h3>
          <el-input
            placeholder="请输入内容"
            v-model="input1"
            clearable
            style="width: 100px"
          >
          </el-input>
        </div>
        <div class="demo1">
          <h3>功率因数类型：</h3>
          <el-select v-model="value5" placeholder="请选择" style="width: 120px">
            <el-option
              v-for="item in options5"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            >
            </el-option>
          </el-select>
        </div>
        <div class="demo1">
          <h3>负荷模型：</h3>
          <el-select v-model="value6" placeholder="请选择" style="width: 120px">
            <el-option
              v-for="item in options6"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            >
            </el-option>
          </el-select>
        </div>
      </div>

      <div class="other">
        <div class="demo1">
          <h3>千瓦：</h3>
          <el-input
            placeholder="请输入内容"
            v-model="input2"
            clearable
            style="width: 120px"
          >
          </el-input>
        </div>
        <div class="demo1">
          <h3>千乏：</h3>
          <el-input
            placeholder="请输入内容"
            v-model="input3"
            clearable
            style="width: 120px"
          >
          </el-input>
        </div>
      </div>

      <div class="other">
        <div class="demo1">
          <h3>负荷应用类型：</h3>
          <el-select v-model="value7" placeholder="请选择" style="width: 120px">
            <el-option
              v-for="item in options7"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            >
            </el-option>
          </el-select>
        </div>
        <div class="demo1">
          <h3>编号：</h3>
          <el-input
            placeholder="请输入内容"
            v-model="input4"
            clearable
            style="width: 120px"
          >
          </el-input>
        </div>
        <div class="demo1">
          <h3>工艺流程序号：</h3>
          <el-input
            placeholder="请输入内容"
            v-model="input4"
            clearable
            style="width: 120px"
          >
          </el-input>
        </div>
        <div class="demo1">
          <h3>类型：</h3>
          <el-select v-model="value7" placeholder="请选择" style="width: 120px">
            <el-option
              v-for="item in options7"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            >
            </el-option>
          </el-select>
        </div>
      </div>

      <div class="definitionOfDemandLoad">
        <h2>需求负荷定义：</h2>
        <div class="demo2">
          <div class="demo3">
            <el-radio v-model="radio1" label="1" border>需求库负荷</el-radio>
            <h3>类型：</h3>
            <el-select
              v-model="value8"
              placeholder="请选择"
              style="width: 120px"
              :disabled="radio1 !== '1'"
            >
              <el-option
                v-for="item in options8"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              ></el-option>
            </el-select>
          </div>
          <div class="demo4">
            <el-radio v-model="radio1" label="2" border>能量因子法</el-radio>
            <h3>负荷类型：</h3>
            <el-select
              v-model="value9"
              placeholder="请选择"
              style="width: 120px"
              :disabled="radio1 !== '2'"
            >
              <el-option
                v-for="item in options9"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              ></el-option>
            </el-select>

            <h3 style="margin-left: 10px">负荷因子：</h3>
            <el-input
              placeholder="请输入内容"
              v-model="input5"
              clearable
              style="width: 120px"
              :disabled="radio1 !== '2'"
            >
            </el-input>
          </div>
        </div>
      </div>

      <div class="other">
        <div class="demo1">
          <h3>负荷注册状态：</h3>
          <el-select v-model="value10" placeholder="请选择" style="width: 120px">
            <el-option
            v-for="item in options10"
            :key="item.value"
            :label="item.label"
            :value="item.value"
            >
          </el-option>
        </el-select>
      </div>
      <div class="demo1">
        <h3>效率%：</h3>
        <el-input
            placeholder="请输入内容"
            v-model="input6"
            clearable
            style="width: 120px"
          >
          </el-input>
      </div>
      <div class="demo1">
          <h3>能源状态：</h3>
          <el-select v-model="value11" placeholder="请选择" style="width: 120px">
            <el-option
            v-for="item in options11"
            :key="item.value"
            :label="item.label"
            :value="item.value"
            >
          </el-option>
        </el-select>
      </div>
      </div>
    </el-form>
  </div>
</template>

<script>
export default {
  data() {
    return {
      form: {},
      value: "10",
      options: [],
      options1: [
        {
          value: "选项1",
          label: "0",
        },
        {
          value: "选项2",
          label: "0.024",
        },
        {
          value: "选项3",
          label: "0.048",
        },
        {
          value: "选项4",
          label: "0.25",
        },
        {
          value: "选项5",
          label: "0.4",
        },
        {
          value: "选项6",
          label: "0.66",
        },
        {
          value: "选项7",
          label: "0.679",
        },
        {
          value: "选项8",
          label: "0.69",
        },
        {
          value: "选项9",
          label: "1",
        },
        {
          value: "选项10",
          label: "1.14",
        },
        {
          value: "选项11",
          label: "1.2",
        },
        {
          value: "选项12",
          label: "3.3",
        },
        {
          value: "选项13",
          label: "4",
        },
        {
          value: "选项14",
          label: "4.16",
        },
        {
          value: "选项15",
          label: "6",
        },
        {
          value: "选项16",
          label: "6.3",
        },
        {
          value: "选项17",
          label: "10",
        },
        {
          value: "选项18",
          label: "10.5",
        },
        {
          value: "选项19",
          label: "12.47",
        },
        {
          value: "选项20",
          label: "13.2",
        },
        {
          value: "选项21",
          label: "13.8",
        },
        {
          value: "选项22",
          label: "15.75",
        },
        {
          value: "选项23",
          label: "20",
        },
        {
          value: "选项24",
          label: "24",
        },
        {
          value: "选项25",
          label: "27.5",
        },
        {
          value: "选项26",
          label: "34.5",
        },
        {
          value: "选项27",
          label: "35",
        },
        {
          value: "选项28",
          label: "110",
        },
        {
          value: "选项29",
          label: "220",
        },
        {
          value: "选项30",
          label: "320",
        },
        {
          value: "选项31",
          label: "330",
        },
        {
          value: "选项32",
          label: "500",
        },
        {
          value: "选项33",
          label: "550",
        },
        {
          value: "选项34",
          label: "750",
        },
        {
          value: "选项35",
          label: "1000",
        },
      ],
      value1: "10",
      options2: [
        {
          value: "选项1",
          label: "ABC",
        },
        {
          value: "选项2",
          label: "A",
        },
        {
          value: "选项3",
          label: "B",
        },
        {
          value: "选项4",
          label: "C",
        },
        {
          value: "选项5",
          label: "AB",
        },
        {
          value: "选项6",
          label: "AC",
        },
        {
          value: "选项7",
          label: "BC",
        },
      ],
      value2: "ABC",
      options3: [
        {
          value: "选项1",
          label: "运行",
        },
        {
          value: "选项2",
          label: "停运",
        },
      ],
      value3: "运行",
      options4: [
        {
          value: "选项1",
          label: "投产",
        },
        {
          value: "选项2",
          label: "基建",
        },
        {
          value: "选项3",
          label: "规划",
        },
        {
          value: "选项4",
          label: "检修",
        },
        {
          value: "选项5",
          label: "堵转",
        },
      ],
      value4: "投产",
      input: "50",
      input1: "0.95",
      options5: [
        {
          value: "选项1",
          label: "滞后",
        },
        {
          value: "选项2",
          label: "超前",
        },
      ],
      value5: "滞后",
      options6: [
        {
          value: "选项1",
          label: "常kVA",
        },
        {
          value: "选项2",
          label: "常I",
        },
        {
          value: "选项3",
          label: "常Z",
        },
      ],
      value6: "常kVA",
      options6: [
        {
          value: "选项1",
          label: "一级",
        },
        {
          value: "选项2",
          label: "二级",
        },
        {
          value: "选项3",
          label: "三级",
        },
        {
          value: "选项4",
          label: "备用",
        },
        {
          value: "选项5",
          label: "虚拟发电负荷",
        },
      ],
      value6: "三级",
      input2: "",
      input3: "",
      input4: "",
      input5: "",
      input6: "",
      options7: [
        {
          value: "选项1",
          label: "动力",
        },
        {
          value: "选项2",
          label: "工艺",
        },
      ],
      value7: "动力",
      radio1: "1",
      options8: [
        {
          value: "选项1",
          label: "通用负荷",
        },
        {
          value: "选项2",
          label: "低电压治理负荷",
        },
        {
          value: "选项3",
          label: "制冷",
        },
        {
          value: "选项4",
          label: "办公园区",
        },
        {
          value: "选项5",
          label: "制热",
        },
        {
          value: "选项6",
          label: "无功设备",
        },
        {
          value: "选项7",
          label: "照明",
        },
        {
          value: "选项8",
          label: "异步电机",
        },
        {
          value: "选项9",
          label: "充电桩",
        },
        {
          value: "选项10",
          label: "Gen",
        },
        {
          value: "选项11",
          label: "Low voltage load",
        },
        {
          value: "选项12",
          label: "Cooling",
        },
        {
          value: "选项13",
          label: "Office load",
        },
        {
          value: "选项14",
          label: "Heating",
        },
        {
          value: "选项15",
          label: "Capacitors",
        },
      ],
      value8: "通用负荷",
      options9: [
        {
          value: "选项1",
          label: "常功率",
        },
        {
          value: "选项2",
          label: "常电流",
        },
        {
          value: "选项3",
          label: "常阻抗",
        },
      ],
      value9: "常功率",
      options10: [
        {
          value: "选项1",
          label: "正常负荷",
        },
        {
          value: "选项2",
          label: "异常负荷",
        },
        {
          value: "选项3",
          label: "等效负荷",
        },
        {
          value: "选项4",
          label: "充电负荷",
        },
        {
          value: "选项5",
          label: "可控负荷",
        },
      ],
      value10: "正常负荷",
      options11: [
        {
          value: "选项1",
          label: "电",
        },
        {
          value: "选项2",
          label: "热",
        },
        {
          value: "选项3",
          label: "冷",
        },
      ],
      value11: "电",
    };
  },
  methods: {},
};
</script>

<style>
.essentialInformation {
  display: flex; /* 启用 Flexbox 布局 */
  justify-content: center; /* 水平居中 */
  align-items: center; /* 垂直居中 */
  width: 1400px;
}
.powerSetting {
  display: flex; /* 启用 Flexbox 布局 */
  /* justify-content: center; 水平居中 */
  align-items: center; /* 垂直居中 */
  width: 1400px;
  margin-left: -115px;
}
.definitionOfDemandLoad {
  display: flex; /* 启用 Flexbox 布局 */
  /* justify-content: center; 水平居中 */
  align-items: center; /* 垂直居中 */
  width: 1400px;
  margin-left: 70px;
}
.other {
  display: flex; /* 启用 Flexbox 布局 */
  /* justify-content: center; 水平居中 */
  align-items: center; /* 垂直居中 */
  width: 1400px;
  margin-left: 185px;
}
.demo {
  display: flex; /* 启用 Flexbox 布局 */
  justify-content: center; /* 水平居中 */
  align-items: center; /* 垂直居中 */
  margin-left: 30px;
}
.demo1 {
  display: flex; /* 启用 Flexbox 布局 */
  justify-content: center; /* 水平居中 */
  align-items: center; /* 垂直居中 */
  margin-left: 7px;
}
.demo2 {
  display: flex; /* 启用 Flexbox 布局 */
  flex-direction: column; /* 设置子元素垂直排列 */
  /* align-items: center; 垂直居中 */
  width: 1200px;
  margin-left: 7px;
  /* background-color: red; */
  height: 100px; /* 根据需要调整高度 */
}

.demo3,
.demo4 {
  display: flex; /* 启用 Flexbox 布局 */
  /* justify-content: center; 水平居中 */
  /* align-items: center; 垂直居中 */
  /* margin: 0px 0; 根据需要调整上下间距 */
  width: 100%; /* 确保元素宽度填满容器 */
}

/* 其他样式保持不变 */
</style>
