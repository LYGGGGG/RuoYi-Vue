<template>
  <div class="category-bar-chart" style="width:100%;height:300px;"></div>
</template>

<script>
import * as echarts from 'echarts'

export default {
  name: 'CategoryBarChart',
  mounted() {
    this.initChart()
  },
  methods: {
    initChart() {
      const chart = echarts.init(document.querySelector('.category-bar-chart'))
      chart.setOption({
        title: {
          text: '商品分类销量排行',
          left: 'center',
          fontSize: 14
        },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: [
          {
            type: 'category',
            data: ['食品', '饮料', '日用品', '生鲜', '家电', '洗护'],
            axisTick: {
              alignWithLabel: true
            }
          }
        ],
        yAxis: [
          {
            type: 'value',
            name: '销量（件）'
          }
        ],
        series: [
          {
            name: '本周销量',
            type: 'bar',
            barWidth: '60%',
            data: [3200, 2800, 1800, 2500, 800, 1200]
          }
        ]
      })
      window.addEventListener('resize', () => {
        chart.resize()
      })
    }
  }
}
</script>
