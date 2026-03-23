<template>
  <div class="inventory-radar-chart" style="width:100%;height:300px;"></div>
</template>

<script>
import * as echarts from 'echarts'

export default {
  name: 'InventoryRadarChart',
  mounted() {
    this.initChart()
  },
  methods: {
    initChart() {
      const chart = echarts.init(document.querySelector('.inventory-radar-chart'))
      chart.setOption({
        title: {
          text: '库存健康度分析',
          left: 'center',
          fontSize: 14
        },
        tooltip: {
          trigger: 'item'
        },
        radar: {
          indicator: [
            { name: '食品类', max: 100 },
            { name: '饮料类', max: 100 },
            { name: '日用品', max: 100 },
            { name: '生鲜类', max: 100 },
            { name: '家电类', max: 100 },
            { name: '洗护类', max: 100 }
          ]
        },
        series: [
          {
            name: '库存健康度',
            type: 'radar',
            data: [
              {
                value: [85, 90, 88, 75, 92, 89],
                name: '当前库存健康度'
              },
              {
                value: [95, 98, 95, 90, 98, 95],
                name: '理想库存健康度'
              }
            ]
          }
        ]
      })
      // 自适应窗口
      window.addEventListener('resize', () => {
        chart.resize()
      })
    }
  }
}
</script>
