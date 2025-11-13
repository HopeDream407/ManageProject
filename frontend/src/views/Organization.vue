<template>
  <div>
    <el-card>
      <div slot="header" style="display: flex; justify-content: space-between; align-items: center;">
        <span>机构列表</span>
        <el-button type="primary" size="small" icon="el-icon-plus" @click="showAddDialog">新增机构</el-button>
      </div>
      
      <el-table :data="orgList" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"/>
        <el-table-column prop="name" label="机构名称"/>
        <el-table-column prop="type" label="机构类型"/>
        <el-table-column prop="level" label="层级" width="80"/>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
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

    <!-- 新增/编辑对话框 -->
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="机构名称">
          <el-input v-model="form.name"/>
        </el-form-item>
        <el-form-item label="机构类型">
          <el-select v-model="form.type" placeholder="请选择">
            <el-option label="集团" value="GROUP"/>
            <el-option label="管理中心" value="MANAGEMENT_CENTER"/>
            <el-option label="直属部门" value="DIRECT_DEPT"/>
            <el-option label="办公室" value="OFFICE"/>
            <el-option label="公司" value="COMPANY"/>
            <el-option label="部门" value="DEPARTMENT"/>
          </el-select>
        </el-form-item>
        <el-form-item label="父机构ID">
          <el-input-number v-model="form.parentId" :min="0"/>
        </el-form-item>
        <el-form-item label="层级">
          <el-input-number v-model="form.level" :min="1" :max="3"/>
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
  name: 'Organization',
  data() {
    return {
      orgList: [],
      dialogVisible: false,
      dialogTitle: '新增机构',
      form: {
        name: '',
        type: '',
        parentId: null,
        level: 1,
        status: 1
      }
    }
  },
  mounted() {
    this.loadData()
  },
  methods: {
    async loadData() {
      try {
        const res = await this.$axios.get('/organization/tree')
        this.orgList = res.data
      } catch (error) {
        this.$message.error('加载数据失败')
      }
    },
    showAddDialog() {
      this.dialogTitle = '新增机构'
      this.form = {
        name: '',
        type: '',
        parentId: null,
        level: 1,
        status: 1
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑机构'
      this.form = { ...row }
      this.dialogVisible = true
    },
    async handleSubmit() {
      try {
        if (this.form.id) {
          await this.$axios.put('/organization', this.form)
        } else {
          await this.$axios.post('/organization', this.form)
        }
        this.$message.success('操作成功')
        this.dialogVisible = false
        this.loadData()
      } catch (error) {
        this.$message.error('操作失败')
      }
    },
    handleDelete(id) {
      this.$confirm('确定要删除该机构吗？', '提示', {
        type: 'warning'
      }).then(async () => {
        try {
          await this.$axios.delete(`/organization/${id}`)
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
