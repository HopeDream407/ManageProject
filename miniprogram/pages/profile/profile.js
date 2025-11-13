Page({
  data: {
    userName: '管理员',
    userRole: '集团管理员'
  },

  onLoad() {
    // 加载用户信息
  },

  gotoRecord() {
    wx.navigateTo({
      url: '/pages/record/record'
    })
  }
})
