const app = getApp()

Page({
  data: {
    totalPoint: 0,
    ranking: 0,
    year: new Date().getFullYear(),
    recentRecords: []
  },

  onLoad() {
    this.loadData()
  },

  onShow() {
    this.loadData()
  },

  async loadData() {
    try {
      // 加载个人积分
      // const pointData = await app.request({
      //   url: '/employee/point'
      // })
      // this.setData({
      //   totalPoint: pointData.totalPoint,
      //   ranking: pointData.ranking
      // })

      // 加载最近记录
      const records = await app.request({
        url: '/point/record/list',
        data: {
          pageNum: 1,
          pageSize: 10
        }
      })
      this.setData({
        recentRecords: records.records || []
      })
    } catch (error) {
      console.error('加载数据失败', error)
    }
  }
})
