<template>
  <div>
    <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :span="6">
        <el-card>
          <div style="font-size: 14px; color: #999;">总机构数</div>
          <div style="font-size: 28px; font-weight: bold; color: #409EFF; margin-top: 10px;">0</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div style="font-size: 14px; color: #999;">总员工数</div>
          <div style="font-size: 28px; font-weight: bold; color: #67C23A; margin-top: 10px;">0</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div style="font-size: 14px; color: #999;">本月积分记录</div>
          <div style="font-size: 28px; font-weight: bold; color: #E6A23C; margin-top: 10px;">0</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div style="font-size: 14px; color: #999;">积分规则数</div>
          <div style="font-size: 28px; font-weight: bold; color: #F56C6C; margin-top: 10px;">0</div>
        </el-card>
      </el-col>
    </el-row>
    
    <el-card>
      <div slot="header">快速入口</div>
      <el-row :gutter="20">
        <el-col :span="6">
          <el-button type="primary" icon="el-icon-edit" @click="$router.push('/entry')" style="width: 100%;">
            积分录入
          </el-button>
        </el-col>
        <el-col :span="6">
          <el-button type="success" icon="el-icon-tickets" @click="$router.push('/record')" style="width: 100%;">
            积分记录
          </el-button>
        </el-col>
        <el-col :span="6">
          <el-button type="warning" icon="el-icon-data-analysis" @click="$router.push('/statistics')" style="width: 100%;">
            统计分析
          </el-button>
        </el-col>
        <el-col :span="6">
          <el-button type="info" icon="el-icon-user" @click="$router.push('/employee')" style="width: 100%;">
            员工管理
          </el-button>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'Dashboard'
}
</script>
