<template>
  <el-container style="height: 100vh">
    <el-aside width="200px" style="background-color: #304156">
      <div style="color: #fff; text-align: center; padding: 20px; font-size: 18px; font-weight: bold;">
        积分管理系统
      </div>
      <el-menu
        :default-active="$route.path"
        class="el-menu-vertical"
        background-color="#304156"
        text-color="#bfcbd9"
        active-text-color="#409EFF"
        router
      >
        <el-menu-item index="/dashboard">
          <i class="el-icon-s-home"></i>
          <span slot="title">首页</span>
        </el-menu-item>
        <el-menu-item index="/organization">
          <i class="el-icon-office-building"></i>
          <span slot="title">机构管理</span>
        </el-menu-item>
        <el-menu-item index="/employee">
          <i class="el-icon-user"></i>
          <span slot="title">员工管理</span>
        </el-menu-item>
        <el-menu-item index="/rule">
          <i class="el-icon-document"></i>
          <span slot="title">积分规则</span>
        </el-menu-item>
        <el-menu-item index="/entry">
          <i class="el-icon-edit"></i>
          <span slot="title">积分录入</span>
        </el-menu-item>
        <el-menu-item index="/record">
          <i class="el-icon-tickets"></i>
          <span slot="title">积分记录</span>
        </el-menu-item>
        <el-menu-item index="/statistics">
          <i class="el-icon-data-analysis"></i>
          <span slot="title">统计分析</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header style="background-color: #fff; border-bottom: 1px solid #e6e6e6; display: flex; align-items: center; justify-content: space-between;">
        <div style="font-size: 18px;">{{ $route.meta.title }}</div>
        <div>
          <span style="margin-right: 20px;">欢迎您，管理员</span>
          <el-button type="text" @click="logout">退出</el-button>
        </div>
      </el-header>
      <el-main style="background-color: #f0f2f5;">
        <router-view/>
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
export default {
  name: 'Layout',
  methods: {
    logout() {
      this.$store.dispatch('logout')
      this.$message.success('退出成功')
      this.$router.push('/login')
    }
  }
}
</script>
