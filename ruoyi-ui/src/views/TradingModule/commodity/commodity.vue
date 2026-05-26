<template>
  <div class="order-main">
    <div>
      <div class="myStock">
        <h2>我的库存：{{ stock }} KWh</h2>
        <div class="stockDemo">
          <el-form :inline="true" :model="formInline1" class="demo-form-inline">
            <el-form-item label="">
              <el-input
                v-model="formInline1.stock"
                placeholder="库存"
              ></el-input>
            </el-form-item>
          </el-form>
        </div>
        <el-button
          class="buttonOfStock"
          type="primary"
          plain
          icon="el-icon-plus"
          @click="addStock"
          >增加库存</el-button
        >
      </div>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button
            type="primary"
            plain
            icon="el-icon-upload2"
            size="mini"
            @click="handleShelves"
            >上架</el-button
          >
        </el-col>
        <!-- <right-toolbar @queryTable="getList"></right-toolbar> -->
      </el-row>
    </div>

    <div v-if="isFormVisible">
      <el-form :inline="true" :model="formInline" class="demo-form-inline">
        <el-form-item label="上架数量">
          <el-input
            v-model="formInline.number"
            placeholder="上架数量"
          ></el-input>
        </el-form-item>
        <el-form-item label="价格">
          <el-input v-model="formInline.price" placeholder="价格"></el-input>
        </el-form-item>
        <el-form-item label="地区">
          <el-cascader
            size="large"
            :options="options"
            v-model="selectedOptions"
            @change="handleChange"
          >
          </el-cascader>
        </el-form-item>
        <el-form-item label="时间段">
          <el-select v-model="value" placeholder="请选择">
            <el-option
              v-for="item in options1"
              :key="item.value"
              :label="item.label"
              :value="item.label"
            >
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="onSubmit">提交上架</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div>
      <el-table :data="tableData" tooltip-effect="dark" style="width: 100%">
        <!-- <el-table-column prop="id" label="序号"> </el-table-column> -->
        <el-table-column prop="number" label="上架数量（KWh）">
        </el-table-column>
        <el-table-column prop="price" label="上架价格（元）"> </el-table-column>
        <el-table-column prop="sellingRegions" label="售卖地区">
        </el-table-column>
        <el-table-column prop="salesPeriod" label="售卖时段"> </el-table-column>
        <!-- <el-table-column prop="create_by" label="创建者" show-overflow-tooltip>
        </el-table-column> -->
        <el-table-column
          prop="createTime"
          label="创建时间"
          show-overflow-tooltip
        >
        </el-table-column>
        <!-- <el-table-column prop="update_by" label="更新者" show-overflow-tooltip>
        </el-table-column>
        <el-table-column
          prop="update_time"
          label="更新时间"
          show-overflow-tooltip
        >
        </el-table-column> -->
        <el-table-column prop="remark" label="备注" show-overflow-tooltip>
        </el-table-column>
        <el-table-column prop="" label="操作" show-overflow-tooltip>
          <template>
            <el-button
              type="warning"
              plain
              icon="el-icon-download"
              size="mini"
              @click="outShelves"
              >下架</el-button
            >
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script>
import {
  selectModuleCommodityByUserName,
  insertModuleCommodityOfStock,
  putOnShelves,
  outOnShelves,
} from "@/api/system/order";
import { regionData } from "element-china-area-data";
export default {
  data() {
    return {
      tableData: [
        {
          // id: null,
          number: null,
          price: null,
          sellingRegions: "",
          salesPeriod: "",
          createTime: "",
          remark: "",
        },
      ],
      stock: null,
      // tableData: [],
      isFormVisible: false, // 控制表单显示的状态
      formInline: {
        number: null,
        price: null,
      },
      formInline1: {
        stock: null,
      },
      shelvesNumber: null,
      options: regionData,
      selectedOptions: [],
      selectedLabels: [], // 用于存储选中项的标签,
      options1: [
        {
          value: "选项1",
          label: "0:00-7:00",
        },
        {
          value: "选项2",
          label: "7:00-11:00",
        },
        {
          value: "选项3",
          label: "11:00-14:00",
        },
        {
          value: "选项4",
          label: "14:00-18:00",
        },
        {
          value: "选项5",
          label: "18:00-22:00",
        },
        {
          value: "选项6",
          label: "22:00-23:00",
        },
      ],
      value: "",
    };
  },
  created() {
    this.getList();
  },
  methods: {
    handleChange(value) {
      if (value.length === 0) {
        this.selectedLabels = [];
      } else {
        this.getSelectedLabels(value);
      }
      console.log(this.selectedLabels)
    },
    getSelectedLabels(value) {
      const labels = [];
      const findLabels = (options, path) => {
        for (let option of options) {
          if (option.value === path[0]) {
            if (path.length === 1) {
              labels.push(option.label);
            } else {
              labels.push(option.label);
              findLabels(option.children, path.slice(1));
            }
            break;
          }
        }
      };
      findLabels(this.options, value);
      this.selectedLabels = labels;
    },
    addStock() {
      insertModuleCommodityOfStock(this.formInline1.stock).then((data) => {
        // this.stock = this.formInline1.stock;
        selectModuleCommodityByUserName().then((data) => {
          console.log(data);
          if (data.number != null && data.number != 0) {
            // this.tableData[0].id = data.id;
            this.tableData[0].number = data.number;
            this.tableData[0].price = data.price;
            this.tableData[0].sellingRegions = data.sellingRegions;
            this.tableData[0].salesPeriod = data.salesPeriod;
            this.tableData[0].createTime = data.createTime;
            this.tableData[0].remark = data.remark;
          }
          this.stock = data.stock;
        });
      });
      this.formInline1.stock = null;
    },
    getList() {
      selectModuleCommodityByUserName().then((data) => {
        console.log(data);
        if (data.number != null && data.number != 0) {
          // this.tableData[0].id = data.id;
          this.tableData[0].number = data.number;
          this.tableData[0].price = data.price;
          this.tableData[0].sellingRegions = data.sellingRegions;
          this.tableData[0].salesPeriod = data.salesPeriod;
          this.tableData[0].createTime = data.createTime;
          this.tableData[0].remark = data.remark;
        }
        this.stock = data.stock;
      });
    },
    handleShelves() {
      if (!this.isFormVisible) {
        this.isFormVisible = !this.isFormVisible;
      } else if (this.isFormVisible) {
        this.isFormVisible = false;
      }
    },
    //提交上架
    onSubmit() {
      var address = this.selectedLabels[0] + this.selectedLabels[1] + this.selectedLabels[2]
      // console.log(address)
      selectModuleCommodityByUserName().then((data) => {
        console.log(data);
        if (data.number != null && data.number != 0) {
          // this.tableData[0].id = data.id;
          this.tableData[0].number = data.number;
          this.tableData[0].price = data.price;
          this.tableData[0].sellingRegions = data.sellingRegions;
          this.tableData[0].salesPeriod = data.salesPeriod;
          this.tableData[0].createTime = data.createTime;
          this.tableData[0].remark = data.remark;
        }
        this.stock = data.stock;
      });
      if (this.tableData[0].number === null) {
        if (this.formInline.number === null || this.formInline.price === null) {
          this.$message.error("请将上架数量和上架价格填写完成再提交");
        } else {
          if (this.formInline.number > this.stock) {
            this.$message.error(
              "上架数量不能超过库存数量，请修改上架数量再提交"
            );
          } else {
            putOnShelves(this.formInline.number, this.formInline.price, address, this.value).then(
              (data) => {
                console.log(data);
                this.stock = this.stock - this.formInline.number;
                selectModuleCommodityByUserName().then((data) => {
                  if (data.number != null && data.number != 0) {
                    console.log(data);
                    // this.tableData[0].id = data.id;
                    this.tableData[0].number = data.number;
                    this.tableData[0].price = data.price;
                    this.tableData[0].sellingRegions = data.sellingRegions;
                    this.tableData[0].salesPeriod = data.salesPeriod;
                    this.tableData[0].createTime = data.createTime;
                    this.tableData[0].remark = data.remark;
                  }
                  this.stock = data.stock;
                  this.isFormVisible = !this.isFormVisible;
                });
              }
            );
          }
          this.isFormVisible = !this.isFormVisible;
        }
      } else {
        this.$message.error("当前用户已有上架数据，请先下架再上架");
      }
      this.formInline.number = null;
      this.formInline.price = null;
      this.selectedOptions = [];
      this.isFormVisible = !this.isFormVisible;
    },
    outShelves() {
      outOnShelves().then((data) => {
        console.log(data);
        selectModuleCommodityByUserName().then((data) => {
          // console.log(data.createTime);
          if (data.number != null && data.number != 0) {
            // this.tableData[0].id = data.id;
            this.tableData[0].number = data.number;
            this.tableData[0].price = data.price;
            this.tableData[0].sellingRegions = data.sellingRegions;
            this.tableData[0].salesPeriod = data.salesPeriod;
            this.tableData[0].createTime = data.createTime;
            this.tableData[0].remark = data.remark;
          }
          this.tableData = [
            {
              // id: null,
              number: null,
              price: null,
              createTime: "",
              remark: "",
            },
          ];
          this.stock = data.stock;
        });
      });
    },
  },
};
</script>

<style>
.order-main {
  /* background-color: red; */
  width: 1660px;
  height: 860px;
  margin: 20px 0 0 5px;
}
.myStock {
  display: flex; /* 使用flex布局 */
  align-items: center; /* 垂直居中对齐 */
}
.buttonOfStock {
  margin-left: 30px;
  margin-top: -13px;
}
.stockDemo {
  margin-left: 30px;
  margin-top: 10px;
}
</style>
