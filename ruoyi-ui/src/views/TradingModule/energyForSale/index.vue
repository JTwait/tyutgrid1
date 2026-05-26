<template>
  <div>
    <div v-if="isFormVisible">
      <el-form :inline="true" :model="formInline" class="demo-form-inline">
        <el-form-item label="购买数量">
          <el-input
            v-model="formInline.buyNumber"
            placeholder="购买数量"
          ></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="onSubmit">确认购买</el-button>
        </el-form-item>
      </el-form>
    </div>
    <div>
      <el-table :data="tableData" tooltip-effect="dark" style="width: 100%">
        <el-table-column prop="id" label="序号"> </el-table-column>
        <el-table-column prop="number" label="上架数量（KWh）"> </el-table-column>
        <el-table-column prop="price" label="上架价格（元）"> </el-table-column>
        <el-table-column prop="sellingRegions" label="售卖地区"> </el-table-column>
        <el-table-column prop="salesPeriod" label="售卖时段"> </el-table-column>
        <el-table-column prop="userName" label="创建者" show-overflow-tooltip>
        </el-table-column>
        <el-table-column
          prop="userAccountAddress"
          label="创建地址"
          show-overflow-tooltip
        >
        </el-table-column>
        <el-table-column
          prop="createTime"
          label="创建时间"
          show-overflow-tooltip
        >
        </el-table-column>
        <el-table-column prop="remark" label="备注" show-overflow-tooltip>
        </el-table-column>
        <el-table-column prop="" label="操作" show-overflow-tooltip>
          <template slot-scope="scope">
            <el-button
              type="warning"
              plain
              icon="el-icon-download"
              size="mini"
              @click="buy(scope.row)"
              >购买</el-button
            >
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script>
import {
  selectModuleCommodityList,
  buyModuleCommodity,
} from "@/api/system/order";
export default {
  data() {
    return {
      tableData: [],
      formInline: {
        buyNumber: null,
      },
      isFormVisible: false, // 控制表单显示的状态
      tableDataOfBuy: [],
    };
  },
  created() {
    this.getList();
  },
  methods: {
    getList() {
      selectModuleCommodityList().then((data) => {
        console.log(data);
        this.tableData = data.rows;
      });
    },
    buy(row) {
      // console.log(row)
      this.tableDataOfBuy = row;
      var username = this.$store.state.user.name;
      if (username === row.userName) {
        this.$message.error("不能购买自己上架的能源");
      } else {
        if (!this.isFormVisible) {
          this.isFormVisible = !this.isFormVisible;
        }
      }
    },
    onSubmit() {
      console.log(this.tableDataOfBuy);
      var num = this.tableDataOfBuy.number;
      if (this.formInline.buyNumber > num) {
        this.$message.error("购买数量不能超过上架数量");
      } else {
        buyModuleCommodity(
          this.tableDataOfBuy.id,
          this.formInline.buyNumber
        ).then((data) => {
          console.log(data);
        });
        this.$message({
          message: "购买成功",
          type: "success",
        });
        this.formInline.buyNumber = null;

      }
      // this.tableData = [];
      selectModuleCommodityList().then((data) => {
          console.log(data.rows);
          this.tableData = data.rows;
        });
      if (this.isFormVisible) {
        this.isFormVisible = !this.isFormVisible;
      }
    },
  },
};
</script>

<style></style>
