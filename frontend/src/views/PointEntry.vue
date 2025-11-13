<template>
  <div>
    <el-card>
      <div slot="header">
        <span>积分录入</span>
        <span style="color: #999; font-size: 12px; margin-left: 10px;">（录入积分后将自动触发层级联动计算）</span>
      </div>
      
      <el-form :model="form" label-width="120px" style="max-width: 600px;">
        <el-form-item label="选择员工">
          <el-select v-model="form.employeeId" filterable placeholder="请选择员工" style="width: 100%;">
            <el-option
              v-for="emp in employees"
              :key="emp.id"
              :label="`${emp.name} (${emp.employeeNo})`"
              :value="emp.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="选择积分规则">
          <el-select v-model="form.ruleId" filterable placeholder="请选择规则" style="width: 100%;">
            <el-option
              v-for="rule in rules"
              :key="rule.id"
              :label="`${rule.ruleName} (${rule.pointValue}分)`"
              :value="rule.id"
            >
              <span style="float: left">{{ rule.ruleName }}</span>
              <span style="float: right; color: #8492a6; font-size: 13px">
                {{ rule.pointValue > 0 ? '+' : '' }}{{ rule.pointValue }}分
              </span>
            </el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="备注说明">
          <el-input v-model="form.remark" type="textarea" :rows="3" placeholder="请输入备注说明"/>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="handleSubmit" :loading="submitting">提交</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card style="margin-top: 20px;">
      <div slot="header">最近录入记录</div>
      <el-table :data="recentRecords" border>
        <el-table-column prop="employeeName" label="员工姓名" width="120"/>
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
        <el-table-column prop="createTime" label="录入时间" width="160"/>
      </el-table>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'PointEntry',
  data() {
    return {
      form: {
        employeeId: null,
        ruleId: null,
        remark: ''
      },
      employees: [],
      rules: [],
      recentRecords: [],
      submitting: false
    }
  },
  mounted() {
    this.loadEmployees()
    this.loadRules()
    this.loadRecentRecords()
  },
  methods: {
    async loadEmployees() {
      try {
        const res = await this.$axios.get('/employee/page', {
          params: { pageNum: 1, pageSize: 1000 }
        })
        this.employees = res.data.records
      } catch (error) {
        this.$message.error('加载员工列表失败')
      }
    },
    async loadRules() {
      try {
        const res = await this.$axios.get('/rule/enabled')
        this.rules = res.data
      } catch (error) {
        this.$message.error('加载规则列表失败')
      }
    },
    async loadRecentRecords() {
      try {
        const res = await this.$axios.get('/point/record/list', {
          params: { pageNum: 1, pageSize: 10 }
        })
        this.recentRecords = res.data.records
      } catch (error) {
        this.$message.error('加载记录失败')
      }
    },
    async handleSubmit() {
      if (!this.form.employeeId) {
        this.$message.warning('请选择员工')
        return
      }
      if (!this.form.ruleId) {
        this.$message.warning('请选择积分规则')
        return
      }

      this.submitting = true
      try {
        await this.$axios.post('/point/record/add', this.form)
        this.$message.success('积分录入成功，已完成层级联动计算！')
        this.handleReset()
        this.loadRecentRecords()
      } catch (error) {
        this.$message.error('积分录入失败')
      } finally {
        this.submitting = false
      }
    },
    handleReset() {
      this.form = {
        employeeId: null,
        ruleId: null,
        remark: ''
      }
    }
  }
}
</script>
