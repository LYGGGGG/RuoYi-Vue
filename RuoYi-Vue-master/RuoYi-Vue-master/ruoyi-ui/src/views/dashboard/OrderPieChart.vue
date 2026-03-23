<template>
  <div class="order-pie-chart" style="width:100%;height:300px;"></div>
</template>

<script>
import * as echarts from 'echarts'

export default {
  name: 'OrderPieChart',
  mounted() {
    this.initChart()
  },
  methods: {
    initChart() {
      const chart = echarts.init(document.querySelector('.order-pie-chart'))
      chart.setOption({
        title: {
          text: '订单类型占比',
          left: 'center',
          fontSize: 14
        },
        tooltip: {
          trigger: 'item'
        },
        legend: {
          orient: 'vertical',
          left: 'left'
        },
        series: [
          {
            name: '订单类型',
            type: 'pie',
            radius: ['40%', '70%'],
            data: [
              { value: 450, name: '到店自提' },
              { value: 320, name: '门店消费' },
              { value: 180, name: '线上配送' },
              { value: 46, name: '退货订单' }
            ],
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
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
