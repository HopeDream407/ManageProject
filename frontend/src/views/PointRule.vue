<template>
  <div>
    <el-card>
      <div slot="header" style="display: flex; justify-content: space-between; align-items: center;">
        <span>积分规则列表</span>
        <el-button type="primary" size="small" icon="el-icon-plus" @click="showAddDialog">新增规则</el-button>
      </div>
      
      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"/>
        <el-table-column prop="ruleName" label="规则名称"/>
        <el-table-column prop="category" label="分类"/>
        <el-table-column prop="pointValue" label="分值" width="100">
          <template slot-scope="scope">
            <span :style="{color: scope.row.pointValue > 0 ? 'green' : 'red'}">
              {{ scope.row.pointValue }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="ruleType" label="类型" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.ruleType === 'ADD' ? 'success' : 'danger'">
              {{ scope.row.ruleType === 'ADD' ? '加分' : '扣分' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="说明"/>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">
              {{ scope.row.status === 1 ? '启用' : '停用' }}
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
    </el-card>

    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="600px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="规则名称">
          <el-input v-model="form.ruleName"/>
        </el-form-item>
        <el-form-item label="规则分类">
          <el-input v-model="form.category"/>
        </el-form-item>
        <el-form-item label="分值">
          <el-input-number v-model="form.pointValue"/>
        </el-form-item>
        <el-form-item label="规则类型">
          <el-radio-group v-model="form.ruleType">
            <el-radio label="ADD">加分</el-radio>
            <el-radio label="DEDUCT">扣分</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="规则说明">
          <el-input v-model="form.description" type="textarea" :rows="3"/>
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
  name: 'PointRule',
  data() {
    return {
      tableData: [],
      dialogVisible: false,
      dialogTitle: '新增规则',
      form: {}
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    async loadData() {
      try {
        const res = await this.$axios.get('/rule/page', {
          params: {
            pageNum: 1,
            pageSize: 100
          }
        })
        this.tableData = res.data.records
      } catch (error) {
        this.$message.error('加载数据失败')
      }
    },
    showAddDialog() {
      this.dialogTitle = '新增规则'
      this.form = {
        ruleName: '',
        category: '',
        pointValue: 0,
        ruleType: 'ADD',
        description: '',
        status: 1
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑规则'
      this.form = { ...row }
      this.dialogVisible = true
    },
    async handleSubmit() {
      try {
        if (this.form.id) {
          await this.$axios.put('/rule', this.form)
        } else {
          await this.$axios.post('/rule', this.form)
        }
        this.$message.success('操作成功')
        this.dialogVisible = false
        this.loadData()
      } catch (error) {
        this.$message.error('操作失败')
      }
    },
    handleDelete(id) {
      this.$confirm('确定要删除该规则吗？', '提示', {
        type: 'warning'
      }).then(async () => {
        try {
          await this.$axios.delete(`/rule/${id}`)
          this.$message.success('删除成功')
          this.loadData()
        } catch (error) {
          this.$message.error('删除失败')
        }
      })
    }
  }
}
</script>
