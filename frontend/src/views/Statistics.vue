<template>
  <div>
    <el-card>
      <div slot="header" style="display: flex; justify-content: space-between; align-items: center;">
        <span>统计分析</span>
        <el-button type="primary" size="small" @click="handleArchive">年度归档</el-button>
      </div>
      
      <el-tabs v-model="activeTab" @tab-click="handleTabChange">
        <el-tab-pane label="机构排名" name="org">
          <el-form :inline="true" style="margin-bottom: 20px;">
            <el-form-item label="年度">
              <el-select v-model="queryForm.year" @change="loadRanking">
                <el-option label="2025年" :value="2025"/>
                <el-option label="2024年" :value="2024"/>
                <el-option label="2023年" :value="2023"/>
              </el-select>
            </el-form-item>
          </el-form>

          <el-table :data="orgRanking" border style="width: 100%">
            <el-table-column prop="ranking" label="排名" width="80">
              <template slot-scope="scope">
                <el-tag v-if="scope.row.ranking === 1" type="danger" effect="dark">🥇</el-tag>
                <el-tag v-else-if="scope.row.ranking === 2" type="warning" effect="dark">🥈</el-tag>
                <el-tag v-else-if="scope.row.ranking === 3" type="success" effect="dark">🥉</el-tag>
                <span v-else>{{ scope.row.ranking }}</span>
              </template>
            </el-table-column>
            <el-table-column prop="targetName" label="机构名称"/>
            <el-table-column prop="totalPoint" label="总积分" width="150">
              <template slot-scope="scope">
                <span style="font-size: 18px; font-weight: bold; color: #409EFF;">
                  {{ scope.row.totalPoint }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="year" label="年度" width="100"/>
          </el-table>
        </el-tab-pane>

        <el-tab-pane label="员工排名" name="emp">
          <el-form :inline="true" style="margin-bottom: 20px;">
            <el-form-item label="年度">
              <el-select v-model="queryForm.year" @change="loadRanking">
                <el-option label="2025年" :value="2025"/>
                <el-option label="2024年" :value="2024"/>
                <el-option label="2023年" :value="2023"/>
              </el-select>
            </el-form-item>
          </el-form>

          <el-table :data="empRanking" border style="width: 100%">
            <el-table-column prop="ranking" label="排名" width="80">
              <template slot-scope="scope">
                <el-tag v-if="scope.row.ranking === 1" type="danger" effect="dark">🥇</el-tag>
                <el-tag v-else-if="scope.row.ranking === 2" type="warning" effect="dark">🥈</el-tag>
                <el-tag v-else-if="scope.row.ranking === 3" type="success" effect="dark">🥉</el-tag>
                <span v-else>{{ scope.row.ranking }}</span>
              </template>
            </el-table-column>
            <el-table-column prop="targetName" label="员工姓名"/>
            <el-table-column prop="totalPoint" label="总积分" width="150">
              <template slot-scope="scope">
                <span style="font-size: 18px; font-weight: bold; color: #67C23A;">
                  {{ scope.row.totalPoint }}
                </span>
              </template>
            </el-table-column>
            <el-table-column prop="year" label="年度" width="100"/>
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'Statistics',
  data() {
    return {
      activeTab: 'org',
      queryForm: {
        year: new Date().getFullYear()
      },
      orgRanking: [],
      empRanking: []
    }
  },
  mounted() {
    this.loadRanking()
  },
  methods: {
    handleTabChange() {
      this.loadRanking()
    },
    async loadRanking() {
      try {
        const type = this.activeTab === 'org' ? 'ORG' : 'EMP'
        const res = await this.$axios.get('/statistics/ranking', {
          params: {
            year: this.queryForm.year,
            type: type
          }
        })
        
        if (type === 'ORG') {
          this.orgRanking = res.data
        } else {
          this.empRanking = res.data
        }
      } catch (error) {
        this.$message.error('加载排名数据失败')
      }
    },
    handleArchive() {
      this.$prompt('请输入要归档的年度', '年度归档', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPattern: /^\d{4}$/,
        inputErrorMessage: '请输入正确的年份格式'
      }).then(async ({ value }) => {
        try {
          await this.$axios.post(`/statistics/archive/${value}`)
          this.$message.success('年度归档成功')
        } catch (error) {
          this.$message.error('年度归档失败')
        }
      })
    }
  }
}
</script>
