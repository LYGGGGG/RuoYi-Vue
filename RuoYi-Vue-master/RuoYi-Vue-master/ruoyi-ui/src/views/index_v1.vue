<template>
  <div class="dashboard-editor-container">
    <!-- 商超核心数据面板（替换原有PanelGroup） -->
    <supermarket-panel-group @handleSetLineChartData="handleSetLineChartData" />

    <!-- 核心趋势图：默认显示商品销量趋势 -->
    <el-row style="background:#fff;padding:16px 16px 0;margin-bottom:32px;">
      <line-chart :chart-data="lineChartData" />
    </el-row>

    <!-- 商超核心数据图表：库存占比、订单类型、商品分类销量 -->
    <el-row :gutter="32">
      <el-col :xs="24" :sm="24" :lg="8">
        <div class="chart-wrapper">
          <inventory-radar-chart /> <!-- 库存健康度雷达图 -->
        </div>
      </el-col>
      <el-col :xs="24" :sm="24" :lg="8">
        <div class="chart-wrapper">
          <order-pie-chart /> <!-- 订单类型占比饼图 -->
        </div>
      </el-col>
      <el-col :xs="24" :sm="24" :lg="8">
        <div class="chart-wrapper">
          <category-bar-chart /> <!-- 商品分类销量柱状图 -->
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>
// 替换为商超专属面板组件
import SupermarketPanelGroup from './dashboard/SupermarketPanelGroup'
import LineChart from './dashboard/LineChart'
// 替换为商超业务图表组件
import InventoryRadarChart from './dashboard/InventoryRadarChart'
import OrderPieChart from './dashboard/OrderPieChart'
import CategoryBarChart from './dashboard/CategoryBarChart'

// 商超核心业务数据（替换原有通用数据）
const lineChartData = {
  // 商品销量趋势
  sales: {
    name: '商品销量',
    expectedData: [500, 550, 600, 580, 620, 650, 700], // 预期销量
    actualData: [480, 520, 590, 560, 630, 640, 680],    // 实际销量
    unit: '件'
  },
  // 订单金额趋势
  orderAmount: {
    name: '订单金额',
    expectedData: [8000, 8500, 9000, 9500, 10000, 10500, 11000],
    actualData: [7800, 8300, 8900, 9200, 9800, 10200, 10800],
    unit: '元'
  },
  // 新会员增长趋势
  newMember: {
    name: '新会员',
    expectedData: [50, 60, 70, 65, 80, 85, 90],
    actualData: [45, 58, 68, 62, 75, 82, 88],
    unit: '人'
  },
  // 库存周转率趋势
  inventoryTurnover: {
    name: '库存周转率',
    expectedData: [60, 65, 70, 75, 80, 85, 90],
    actualData: [58, 62, 68, 72, 78, 80, 88],
    unit: '%'
  }
}

export default {
  name: 'SupermarketIndex',
  components: {
    SupermarketPanelGroup,
    LineChart,
    InventoryRadarChart,
    OrderPieChart,
    CategoryBarChart
  },
  data() {
    return {
      // 默认显示商品销量趋势
      lineChartData: lineChartData.sales
    }
  },
  methods: {
    // 切换不同业务趋势图
    handleSetLineChartData(type) {
      this.lineChartData = lineChartData[type] || lineChartData.sales
    }
  }
}
</script>

<style lang="scss" scoped>
.dashboard-editor-container {
  padding: 32px;
  background-color: rgb(240, 242, 245);
  position: relative;

  .chart-wrapper {
    background: #fff;
    padding: 16px 16px 0;
    margin-bottom: 32px;
    border-radius: 8px;
    box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
  }
}

@media (max-width:1024px) {
  .dashboard-editor-container {
    padding: 16px;
  }
  .chart-wrapper {
    padding: 8px;
    margin-bottom: 16px;
  }
}
</style>
