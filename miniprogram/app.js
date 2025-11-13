App({
  globalData: {
    userInfo: null,
    baseUrl: 'http://localhost:8080/api'
  },
  
  onLaunch() {
    // 小程序启动时检查登录状态
    const token = wx.getStorageSync('token')
    if (token) {
      this.getUserInfo()
    }
  },

  // 获取用户信息
  getUserInfo() {
    // TODO: 从后端获取用户信息
    console.log('获取用户信息')
  },

  // 封装请求方法
  request(options) {
    const token = wx.getStorageSync('token')
    return new Promise((resolve, reject) => {
      wx.request({
        url: this.globalData.baseUrl + options.url,
        method: options.method || 'GET',
        data: options.data || {},
        header: {
          'Content-Type': 'application/json',
          'Authorization': token ? `Bearer ${token}` : ''
        },
        success(res) {
          if (res.data.success) {
            resolve(res.data.data)
          } else {
            wx.showToast({
              title: res.data.message || '请求失败',
              icon: 'none'
            })
            reject(res.data.message)
          }
        },
        fail(error) {
          wx.showToast({
            title: '网络错误',
            icon: 'none'
          })
          reject(error)
        }
      })
    })
  }
})
