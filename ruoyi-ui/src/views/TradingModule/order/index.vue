<template>
  <div class="order-main">
    <!-- <div class="order-form">
      <el-form
        :inline="true"
        :model="formInline"
        class="demo-form-inline"
        v-show="showSearch"
      >
        <el-form-item label="订单号">
          <el-input
            v-model="formInline.number"
            placeholder="订单号"
            clearable
          ></el-input>
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            icon="el-icon-search"
            size="mini"
            @click="handleQuery"
            >搜索</el-button
          >
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery"
            >重置</el-button
          >
        </el-form-item>
      </el-form>
    </div> -->

    <!-- <div>
      <el-row :gutter="10" class="mb8">
        <right-toolbar
          :showSearch.sync="showSearch"
          @queryTable="getList"
        ></right-toolbar>
      </el-row>
    </div> -->

    <div>
      <el-button @click="resetDateFilter">清除日期过滤器</el-button>
      <el-button @click="clearFilter">清除所有过滤器</el-button>
      <el-table ref="filterTable" :data="tableData" style="width: 100%">
        <el-table-column prop="id" label="序号" width="55"> </el-table-column>
        <el-table-column prop="number" label="订单号" width="120">
        </el-table-column>
        <el-table-column prop="userId" label="买家id" show-overflow-tooltip>
        </el-table-column>
        <el-table-column prop="userName" label="买家名称" show-overflow-tooltip>
        </el-table-column>
        <el-table-column
          prop="userAccountAddress"
          label="买家地址"
          show-overflow-tooltip
        >
        </el-table-column>
        <el-table-column prop="sellerId" label="卖家id" show-overflow-tooltip>
        </el-table-column>
        <el-table-column
          prop="sellerName"
          label="卖家名称"
          show-overflow-tooltip
        >
        </el-table-column>
        <el-table-column
          prop="sellerAccountAddress"
          label="卖家地址"
          show-overflow-tooltip
        >
        </el-table-column>
        <el-table-column
          prop="buyContent"
          label="购买内容（KWh）"
          show-overflow-tooltip
          sortable
          column-key="buyContent"
          :filters="contentFilters"
          :filter-method="filterHandlerOfContent"
        >
        </el-table-column>
        <el-table-column
          prop="buyTime"
          label="购买时间"
          show-overflow-tooltip
          sortable
          column-key="buyTime"
          :filters="dateFilters"
          :filter-method="filterHandler"
        >
        </el-table-column>
        <el-table-column prop="amount" label="实付金额（元）" show-overflow-tooltip sortable
          column-key="amount"
          :filters="amountFilters"
          :filter-method="filterHandlerOfAmount">
        </el-table-column>
        <el-table-column prop="remark" label="备注" show-overflow-tooltip>
        </el-table-column>
      </el-table>
      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
    </div>
  </div>
</template>

<script>
import {
  selectModuleOrderList,
  selectModuleOrderListOfCondition,
} from "@/api/system/order";
export default {
  data() {
    return {
      // 显示搜索条件
      showSearch: true,
      formInline: {
        number: "",
        date: "",
      },
      // 总条数
      total: 0,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
      },
      tableData: [
        // {
        //   id: "1",
        //   number: "10010101",
        //   user_id: "10010101",
        //   user_name: "ry",
        //   user_account_address: "adsf1534afg13",
        //   seller_id: "10010101",
        //   seller_name: "ry",
        //   seller_account_address: "asdfs9496aaf",
        //   buy_content: "1000",
        //   buy_time: "2024-8-29",
        //   amount: "1000000",
        //   remark: "null",
        // },
      ],
      dateFilters: [],
      contentFilters: [],
      amountFilters: [],
    };
  },
  created() {
    this.getList();
  },
  methods: {
    // handleQuery() {
    //   console.log("111")
    //   selectModuleOrderListOfCondition(this.formInline.number, this.formInline.date).then((data) => {
    //     console.log(data);
    //   })
    // },
    // resetQuery() {
    //   this.date = "";
    //   this.formInline.number = "";
    // },
    resetDateFilter() {
      this.$refs.filterTable.clearFilter("buyTime");
    },
    clearFilter() {
      this.$refs.filterTable.clearFilter();
    },
    filterHandler(value, row, column) {
      const property = column["property"];
      return row[property] === value;
    },
    filterHandlerOfContent(value, row, column) {
      const property = column["property"];
      return row[property] === value;
    },
    filterHandlerOfAmount(value, row, column) {
      const property = column["property"];
      return row[property] === value;
    },
    generateDateFilters() {
      const dates = this.tableData.map((item) => item.buyTime);
      console.log(dates);
      const uniqueDates = [...new Set(dates)];
      this.dateFilters = uniqueDates.map((date) => ({
        text: date,
        value: date,
      }));

      const contents = this.tableData.map((item) => item.buyContent);
      console.log(contents);
      const uniqueContents = [...new Set(contents)];
      this.contentFilters = uniqueContents.map((content) => ({
        text: content,
        value: content,
      }));

      const amounts = this.tableData.map((item) => item.amount);
      console.log(amounts);
      const uniqueAmounts = [...new Set(amounts)];
      this.amountFilters = uniqueAmounts.map((amount) => ({
        text: amount,
        value: amount,
      }));
    },
    getList() {
      selectModuleOrderList(this.queryParams).then((data) => {
        console.log(data);
        console.log(data.rows);
        this.tableData = data.rows;
        this.total = data.total;
        this.generateDateFilters();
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
.order-form {
  /* background-color: red; */
  margin: 10px 0 0 5px;
}
</style>
