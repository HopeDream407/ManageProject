const app = getApp()

Page({
  data: {
    activeTab: 'org',
    rankingList: [],
    year: new Date().getFullYear()
  },

  onLoad() {
    this.loadRanking()
  },

  switchTab(e) {
    const tab = e.currentTarget.dataset.tab
    this.setData({
      activeTab: tab
    })
    this.loadRanking()
  },

  async loadRanking() {
    try {
      const type = this.data.activeTab === 'org' ? 'ORG' : 'EMP'
      const data = await app.request({
        url: '/statistics/ranking',
        data: {
          year: this.data.year,
          type: type
        }
      })
      this.setData({
        rankingList: data || []
      })
    } catch (error) {
      console.error('加载排名失败', error)
    }
  }
})
