<template>
  <div>
    <el-card>
      <div slot="header" style="display: flex; justify-content: space-between; align-items: center;">
        <span>员工列表</span>
        <el-button type="primary" size="small" icon="el-icon-plus" @click="showAddDialog">新增员工</el-button>
      </div>
      
      <el-form :inline="true" style="margin-bottom: 20px;">
        <el-form-item label="姓名">
          <el-input v-model="searchForm.name" placeholder="请输入员工姓名" clearable/>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData">查询</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"/>
        <el-table-column prop="name" label="姓名"/>
        <el-table-column prop="employeeNo" label="工号"/>
        <el-table-column prop="phone" label="电话"/>
        <el-table-column prop="role" label="角色"/>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '在职' : '离职' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template slot-scope="scope">
            <el-button size="mini" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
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

    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="员工姓名">
          <el-input v-model="form.name"/>
        </el-form-item>
        <el-form-item label="员工工号">
          <el-input v-model="form.employeeNo"/>
        </el-form-item>
        <el-form-item label="所属机构">
          <el-input-number v-model="form.orgId" :min="1"/>
        </el-form-item>
        <el-form-item label="联系电话">
          <el-input v-model="form.phone"/>
        </el-form-item>
        <el-form-item label="角色">
          <el-select v-model="form.role" placeholder="请选择">
            <el-option label="集团管理员" value="GROUP_ADMIN"/>
            <el-option label="公司管理员" value="COMPANY_ADMIN"/>
            <el-option label="部门管理员" value="DEPT_ADMIN"/>
            <el-option label="普通员工" value="EMPLOYEE"/>
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-switch v-model="form.status" :active-value="1" :inactive-value="0"/>
        </el-form-item>
      </el-form>
      <span slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Employee',
  data() {
    return {
      searchForm: {
        name: ''
      },
      tableData: [],
      pagination: {
        pageNum: 1,
        pageSize: 10,
        total: 0
      },
      dialogVisible: false,
      dialogTitle: '新增员工',
      form: {}
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    async loadData() {
      try {
        const res = await this.$axios.get('/employee/page', {
          params: {
            pageNum: this.pagination.pageNum,
            pageSize: this.pagination.pageSize,
            name: this.searchForm.name
          }
        })
        this.tableData = res.data.records
        this.pagination.total = res.data.total
      } catch (error) {
        this.$message.error('加载数据失败')
      }
    },
    showAddDialog() {
      this.dialogTitle = '新增员工'
      this.form = {
        name: '',
        employeeNo: '',
        orgId: 1,
        phone: '',
        role: 'EMPLOYEE',
        status: 1
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑员工'
      this.form = { ...row }
      this.dialogVisible = true
    },
    async handleSubmit() {
      try {
        if (this.form.id) {
          await this.$axios.put('/employee', this.form)
        } else {
          await this.$axios.post('/employee', this.form)
        }
        this.$message.success('操作成功')
        this.dialogVisible = false
        this.loadData()
      } catch (error) {
        this.$message.error('操作失败')
      }
    },
    handleDelete(id) {
      this.$confirm('确定要删除该员工吗？', '提示', {
        type: 'warning'
      }).then(async () => {
        try {
          await this.$axios.delete(`/employee/${id}`)
          this.$message.success('删除成功')
          this.loadData()
        } catch (error) {
          this.$message.error('删除失败')
        }
      })
    },
    handlePageChange(page) {
      this.pagination.pageNum = page
      this.loadData()
    }
  }
}
</script>
