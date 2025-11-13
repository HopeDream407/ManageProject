<template>
  <div>
    <el-card>
      <div slot="header">积分记录查询</div>
      
      <el-form :inline="true" :model="searchForm" style="margin-bottom: 20px;">
        <el-form-item label="年度">
          <el-select v-model="searchForm.year" placeholder="请选择年度" clearable>
            <el-option label="2025年" :value="2025"/>
            <el-option label="2024年" :value="2024"/>
            <el-option label="2023年" :value="2023"/>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData">查询</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"/>
        <el-table-column prop="employeeName" label="员工姓名" width="120"/>
        <el-table-column prop="orgName" label="所属机构" width="150"/>
        <el-table-column prop="ruleName" label="规则名称"/>
        <el-table-column prop="pointValue" label="分值" width="100">
          <template slot-scope="scope">
            <span :style="{color: scope.row.pointValue > 0 ? 'green' : 'red', fontWeight: 'bold'}">
              {{ scope.row.pointValue > 0 ? '+' : '' }}{{ scope.row.pointValue }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="remark" label="备注" show-overflow-tooltip/>
        <el-table-column prop="creatorName" label="录入人" width="100"/>
        <el-table-column prop="year" label="年度" width="80"/>
        <el-table-column prop="createTime" label="录入时间" width="160"/>
      </el-table>

      <el-pagination
        style="margin-top: 20px; text-align: right;"
        @current-change="handlePageChange"
        :current-page="pagination.pageNum"
        :page-size="pagination.pageSize"
        :total="pagination.total"
        layout="total, prev, pager, next"
      />
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'PointRecord',
  data() {
    return {
      searchForm: {
        year: new Date().getFullYear()
      },
      tableData: [],
      pagination: {
        pageNum: 1,
        pageSize: 20,
        total: 0
      }
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    async loadData() {
      try {
        const res = await this.$axios.get('/point/record/list', {
          params: {
            pageNum: this.pagination.pageNum,
            pageSize: this.pagination.pageSize,
            year: this.searchForm.year
          }
        })
        this.tableData = res.data.records
        this.pagination.total = res.data.total
      } catch (error) {
        this.$message.error('加载数据失败')
      }
    },
    handleReset() {
      this.searchForm = {
        year: new Date().getFullYear()
      }
      this.pagination.pageNum = 1
      this.loadData()
    },
    handlePageChange(page) {
      this.pagination.pageNum = page
      this.loadData()
    }
  }
}
</script>
