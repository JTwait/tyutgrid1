<template>
  <div class="allConst">
    <div class="one">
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

    <div class="one">
      <div class="demo">
        <h3>额定KVA：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input"
          clearable
          style="width: 100px"
        >
        </el-input>
      </div>
      <div class="demo">
        <h3>额定功率因数：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input1"
          clearable
          style="width: 100px"
        >
        </el-input>
      </div>
      <div class="demo">
        <h3>有功功率KW：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input2"
          clearable
          style="width: 100px"
        >
        </el-input>
      </div>
      <div class="demo">
        <h3>无功功率kVAR：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input3"
          clearable
          style="width: 100px"
        >
        </el-input>
      </div>
      <div class="demo">
        <h3>限定电流(A)：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input4"
          clearable
          style="width: 100px"
        >
        </el-input>
      </div>
    </div>

    <div class="one">
      <div class="demo">
        <h3>安排：</h3>
        <el-select v-model="value5" placeholder="请选择" style="width: 180px">
          <el-option
            v-for="item in options5"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          >
          </el-option>
        </el-select>
      </div>
      <div class="demo">
        <h3>初始有功：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input5"
          clearable
          style="width: 120px"
        >
        </el-input>
      </div>
      <div class="demo">
        <h3>初始无功：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input6"
          clearable
          style="width: 120px"
        >
        </el-input>
      </div>
    </div>

    <div class="one">
      <div class="demo">
        <h3>发电机类型：</h3>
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
      <div class="demo">
        <h3>日运行类型：</h3>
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

    <div class="one">
      <div class="demo">
        <h2>Xdpp：</h2>
        <h3>正序：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input7"
          clearable
          style="width: 120px"
        >
        </el-input>
      </div>
      <div class="demo">
        <h3>负序：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input8"
          clearable
          style="width: 120px"
        >
        </el-input>
      </div>
      <div class="demo">
        <h3>零序：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input9"
          clearable
          style="width: 120px"
        >
        </el-input>
      </div>
      <div class="demo">
        <h2>X/R：</h2>
        <h3>正序：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input10"
          clearable
          style="width: 120px"
        >
        </el-input>
      </div>
      <div class="demo">
        <h3>负序：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input11"
          clearable
          style="width: 120px"
        >
        </el-input>
      </div>
      <div class="demo">
        <h3>零序：</h3>
        <el-input
          placeholder="请输入内容"
          v-model="input12"
          clearable
          style="width: 120px"
        >
        </el-input>
      </div>
    </div>

    <div class="one">
      <div class="demo">
          <h2>Xdp：</h2>
          <el-input
            placeholder="请输入内容"
            v-model="input13"
            clearable
            style="width: 120px"
          ></el-input>
        </div>
        <div class="demo">
          <h2>Xd：</h2>
          <el-input
            placeholder="请输入内容"
            v-model="input14"
            clearable
            style="width: 120px"
          ></el-input>
        </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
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
      options5: [
        {
          value: "选项1",
          label: "kW & Volts(PV)",
        },
        {
          value: "选项2",
          label: "kW & kVar(PQ)",
        },
        {
          value: "选项3",
          label: "Volts & Angle(SB)",
        },
      ],
      value5: "Volts & Angle(SB)",
      options6: [
        {
          value: "选项1",
          label: "常规发电",
        },
        {
          value: "选项2",
          label: "风力发电",
        },
        {
          value: "选项3",
          label: "光伏发电",
        },
        {
          value: "选项4",
          label: "储能发电",
        },
        {
          value: "选项5",
          label: "水力发电机",
        },
        {
          value: "选项6",
          label: "燃气发电机",
        },
        {
          value: "选项7",
          label: "抽蓄电机",
        },
        {
          value: "选项8",
          label: "核电电机",
        },
        {
          value: "选项9",
          label: "等效电源",
        },
      ],
      value6: "储能发电",
      options7: [
        {
          value: "选项1",
          label: "日发电曲线",
        },
        {
          value: "选项2",
          label: "日计划发电",
        },
      ],
      value7: "日发电曲线",

      input: "120",
      input1: "0.97",
      input2: "116.4",
      input3: "29.17",
      input4: "7",
      input5: "0",
      input6: "0",
      input7: "0.17",
      input8: "0.17",
      input9: "0.17",
      input10: "5",
      input11: "5",
      input12: "5",
      input13: "0.29",
      input14: "2.75",
    };
  },
  methods: {},
};
</script>

<style>
.allConst {
  width: 1400px;
  height: 640px;
  /* background-color: red; */
}
.one {
  width: 1400px;
  height: 80px;
  /* background-color: blue; */
  display: flex; /* 启用 Flexbox 布局 */
  justify-content: left; /* 水平居左 */
}
</style>
