const app = getApp()

Page({
  data: {
    employees: [],
    rules: [],
    selectedEmployee: null,
    selectedRule: null,
    remark: ''
  },

  onLoad() {
    this.loadEmployees()
    this.loadRules()
  },

  async loadEmployees() {
    try {
      const data = await app.request({
        url: '/employee/page',
        data: { pageNum: 1, pageSize: 1000 }
      })
      this.setData({
        employees: data.records || []
      })
    } catch (error) {
      console.error('加载员工列表失败', error)
    }
  },

  async loadRules() {
    try {
      const data = await app.request({
        url: '/rule/enabled'
      })
      this.setData({
        rules: data || []
      })
    } catch (error) {
      console.error('加载规则列表失败', error)
    }
  },

  onEmployeeChange(e) {
    const index = e.detail.value
    this.setData({
      selectedEmployee: this.data.employees[index]
    })
  },

  onRuleChange(e) {
    const index = e.detail.value
    this.setData({
      selectedRule: this.data.rules[index]
    })
  },

  onRemarkInput(e) {
    this.setData({
      remark: e.detail.value
    })
  },

  async handleSubmit() {
    if (!this.data.selectedEmployee) {
      wx.showToast({
        title: '请选择员工',
        icon: 'none'
      })
      return
    }

    if (!this.data.selectedRule) {
      wx.showToast({
        title: '请选择规则',
        icon: 'none'
      })
      return
    }

    try {
      await app.request({
        url: '/point/record/add',
        method: 'POST',
        data: {
          employeeId: this.data.selectedEmployee.id,
          ruleId: this.data.selectedRule.id,
          remark: this.data.remark
        }
      })

      wx.showToast({
        title: '录入成功',
        icon: 'success'
      })

      // 重置表单
      this.setData({
        selectedEmployee: null,
        selectedRule: null,
        remark: ''
      })
    } catch (error) {
      wx.showToast({
        title: '录入失败',
        icon: 'none'
      })
    }
  }
})
